"""Builds the RI golden-test crops for omr-ocr's device tests from the farid-cv-form sample photos.

For every sample sheet and tally section (B to G) it:
1. cuts the section the way the app's cropper does (farid_ri.app_crop: outer edge of the corner rings, gray);
2. shrinks it to at most MAX_WIDTH px wide (INTER_AREA), keeping its shape, and saves it as a gray PNG;
3. reads that PNG with reader.py, the Python twin of the app's reader, and stores its decision for every
   bubble next to the ground truth, so the Kotlin test can check both the values and the reader itself.

farid-cv-form is only read. Run it with any Python 3.10+ that has numpy and opencv-python-headless:

    PYTHONDONTWRITEBYTECODE=1 python omr-ocr/tools/make_ri_golden_crops.py \\
        --farid "../farid-cv-form" --out omr-ocr/src/androidDeviceTest/resources/golden/ri

Bubble decisions are one character per bubble, in the reader's order (cells, rows, columns):
"." empty, "G" counted (green ring), "O" counted but not sure (orange), "o" not counted but not sure
(dashed orange).
"""
import argparse
import json
import sys
from pathlib import Path

import cv2

MAX_WIDTH = 600
SAMPLES = range(1, 11)


def decisions(bubbles):
    return "".join(
        ("O" if b["unsure"] else "G") if b["counted"] else ("o" if b["unsure"] else ".") for b in bubbles
    )


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--farid", required=True, help="path to the farid-cv-form checkout")
    ap.add_argument("--out", required=True, help="folder for the PNGs and cases.json")
    args = ap.parse_args()

    sys.path.insert(0, str(Path(args.farid).resolve() / "tools" / "kmp-measure"))
    import farid_ri  # noqa: E402
    import reader  # noqa: E402

    layout = json.loads((Path(args.farid) / "tools" / "kmp-measure" / "layouts" / "ri_v21.json").read_text())
    sections = {s["id"]: s for s in layout["sections"]}
    spec = layout["bubbleSpecs"]["RI_V21"]

    out = Path(args.out)
    out.mkdir(parents=True, exist_ok=True)
    cases = []
    for sample in SAMPLES:
        photo = None
        for letter in farid_ri.SECTIONS:
            photo = farid_ri.load_photo(sample, letter)
            crop = farid_ri.app_crop(photo, letter)
            h, w = crop.shape
            if w > MAX_WIDTH:
                crop = cv2.resize(crop, (MAX_WIDTH, round(h * MAX_WIDTH / w)), interpolation=cv2.INTER_AREA)
            name = f"sample-{sample:02d}-{letter}.png"
            cv2.imwrite(str(out / name), crop, [cv2.IMWRITE_PNG_COMPRESSION, 9])
            saved = cv2.imread(str(out / name), cv2.IMREAD_GRAYSCALE)

            section = sections[letter]
            read = reader.read_section(saved, section, spec)
            expected = farid_ri.expected_values(sample, letter)
            case = {"file": name, "section": letter, "values": expected, "reference": {"status": read["status"]}}
            if read["status"] == "ok":
                counts = {c["key"]: str(c["count"]) for c in read["cells"]}
                case["reference"].update(
                    upsideDown=read["upside_down"],
                    orange=sum(b["unsure"] for b in read["bubbles"]),
                    bubbles=decisions(read["bubbles"]),
                    matchesGroundTruth=counts == expected,
                )
            cases.append(case)
            print(f"{name} {crop.shape[1]}x{crop.shape[0]} {case['reference']['status']} "
                  f"orange={case['reference'].get('orange')} truth={case['reference'].get('matchesGroundTruth')}")

    (out / "cases.json").write_text(json.dumps({"form": layout["form"], "cases": cases}, indent=1) + "\n")
    ok = [c for c in cases if c["reference"]["status"] == "ok"]
    print(f"{len(ok)}/{len(cases)} read, {sum(c['reference']['matchesGroundTruth'] for c in ok)} match the ground truth, "
          f"{sum(c['reference']['orange'] for c in ok)} orange rings in {sum(c['reference']['orange'] > 0 for c in ok)} photos")


if __name__ == "__main__":
    main()
