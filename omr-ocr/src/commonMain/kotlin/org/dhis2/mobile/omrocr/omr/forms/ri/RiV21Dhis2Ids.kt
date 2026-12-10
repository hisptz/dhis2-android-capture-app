package org.dhis2.mobile.omrocr.omr.forms.ri

import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target

/**
 * The DHIS2 ids every count of the RI v2.1 sheet is saved to. This is the only file in the app that
 * holds RI DHIS2 ids.
 *
 * How to change them:
 * - A count must go to another data element or category option combo: change that one line.
 * - The data set uid changed (for example the data set was re-imported): change `dataSetUid`.
 * - Another server with other ids (training, test): copy [RI_V2] to a new `val` in this file, give it
 *   that server's ids and add it to [ALL]. The app uses the id set whose `dataSetUid` matches the data
 *   set the user opened. Two id sets with the same `dataSetUid` fail the build (OmrFormsTest).
 * - A new printed section: add its cells to [RiV21Layout] and one line per cell key here.
 * - Never rename a key to move a value: keys name what is printed on paper.
 *
 * Every id set must have exactly one target per cell key of [RiV21Layout]; OmrFormsTest checks it,
 * and the phone checks the ids against the data set's metadata before showing the scan tiles.
 */
internal object RiV21Dhis2Ids {
    /** RI v2 (data set D8b6NdpAPFv). */
    val RI_V2 =
        Dhis2IdSet(
            name = "RI v2",
            dataSetUid = "D8b6NdpAPFv",
            targets = RI_V2_TARGETS,
        )

    /** Every id set the app knows. The one whose `dataSetUid` matches the opened data set is used. */
    val ALL = listOf(RI_V2)
}

/** Cell key of [RiV21Layout] to the data element and category option combo its count is saved to. */
private val RI_V2_TARGETS =
    mapOf(
        // B - Children vaccinated
        "B | Children vaccinated | Boys | 0-11m" to target(dataElement = "K4LB3bxabvR", categoryOptionCombo = "QUkNMuyz5Qc"),
        "B | Children vaccinated | Girls | 0-11m" to target(dataElement = "K4LB3bxabvR", categoryOptionCombo = "IM4zxmpQ2jy"),
        "B | Children vaccinated | Boys | 12-23m" to target(dataElement = "K4LB3bxabvR", categoryOptionCombo = "UZMfVOHm7TG"),
        "B | Children vaccinated | Girls | 12-23m" to target(dataElement = "K4LB3bxabvR", categoryOptionCombo = "no5nHlb4UZY"),
        "B | Children vaccinated | Boys | 24-59m" to target(dataElement = "K4LB3bxabvR", categoryOptionCombo = "jLN5DG0d2U0"),
        "B | Children vaccinated | Girls | 24-59m" to target(dataElement = "K4LB3bxabvR", categoryOptionCombo = "rvl05UWuiih"),
        // C - Vaccinations (0-5m)
        "C | BCG | Boys" to target(dataElement = "lmjlXdESFpK", categoryOptionCombo = "z5dr6v7Sof3"),
        "C | BCG | Girls" to target(dataElement = "lmjlXdESFpK", categoryOptionCombo = "fXXdraBuvG0"),
        "C | OPV 0 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "KQ7ZtJDoosJ"),
        "C | OPV 0 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "RzOzet4d0YB"),
        "C | OPV 1 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "z5dr6v7Sof3"),
        "C | OPV 1 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "fXXdraBuvG0"),
        "C | OPV 2 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "hso5xkhau6f"),
        "C | OPV 2 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "OevoZIbHdgz"),
        "C | OPV 3 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "BguOiA8Txf0"),
        "C | OPV 3 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "iGQcXfA8sg0"),
        "C | IPV 1 | Boys" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "z5dr6v7Sof3"),
        "C | IPV 1 | Girls" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "fXXdraBuvG0"),
        "C | IPV 2 | Boys" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "hso5xkhau6f"),
        "C | IPV 2 | Girls" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "OevoZIbHdgz"),
        "C | Penta 1 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "z5dr6v7Sof3"),
        "C | Penta 1 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "fXXdraBuvG0"),
        "C | Penta 2 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "hso5xkhau6f"),
        "C | Penta 2 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "OevoZIbHdgz"),
        "C | Penta 3 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "BguOiA8Txf0"),
        "C | Penta 3 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "iGQcXfA8sg0"),
        "C | PCV 1 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "z5dr6v7Sof3"),
        "C | PCV 1 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "fXXdraBuvG0"),
        "C | PCV 2 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "hso5xkhau6f"),
        "C | PCV 2 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "OevoZIbHdgz"),
        "C | PCV 3 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "BguOiA8Txf0"),
        "C | PCV 3 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "iGQcXfA8sg0"),
        "C | Rota 1 | Boys" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "z5dr6v7Sof3"),
        "C | Rota 1 | Girls" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "fXXdraBuvG0"),
        "C | Rota 2 | Boys" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "hso5xkhau6f"),
        "C | Rota 2 | Girls" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "OevoZIbHdgz"),
        // D - Vaccinations (6-11m)
        "D | BCG | Boys" to target(dataElement = "lmjlXdESFpK", categoryOptionCombo = "gzG6um4LCzk"),
        "D | BCG | Girls" to target(dataElement = "lmjlXdESFpK", categoryOptionCombo = "VvkGouIixwt"),
        "D | OPV 1 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "gzG6um4LCzk"),
        "D | OPV 1 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "VvkGouIixwt"),
        "D | OPV 2 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "RBh8aYFkF6x"),
        "D | OPV 2 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "beLG27W45xv"),
        "D | OPV 3 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "vVJM0ztRD0x"),
        "D | OPV 3 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "Vvt6yRPqKfk"),
        "D | IPV 1 | Boys" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "gzG6um4LCzk"),
        "D | IPV 1 | Girls" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "VvkGouIixwt"),
        "D | IPV 2 | Boys" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "RBh8aYFkF6x"),
        "D | IPV 2 | Girls" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "beLG27W45xv"),
        "D | Penta 1 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "gzG6um4LCzk"),
        "D | Penta 1 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "VvkGouIixwt"),
        "D | Penta 2 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "RBh8aYFkF6x"),
        "D | Penta 2 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "beLG27W45xv"),
        "D | Penta 3 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "vVJM0ztRD0x"),
        "D | Penta 3 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "Vvt6yRPqKfk"),
        "D | PCV 1 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "gzG6um4LCzk"),
        "D | PCV 1 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "VvkGouIixwt"),
        "D | PCV 2 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "RBh8aYFkF6x"),
        "D | PCV 2 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "beLG27W45xv"),
        "D | PCV 3 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "vVJM0ztRD0x"),
        "D | PCV 3 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "Vvt6yRPqKfk"),
        "D | Rota 1 | Boys" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "gzG6um4LCzk"),
        "D | Rota 1 | Girls" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "VvkGouIixwt"),
        "D | Rota 2 | Boys" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "RBh8aYFkF6x"),
        "D | Rota 2 | Girls" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "beLG27W45xv"),
        "D | MR 1 | Boys" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "gzG6um4LCzk"),
        "D | MR 1 | Girls" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "VvkGouIixwt"),
        // E - Vaccinations (12-23m)
        "E | OPV 1 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "YZgl6t0nMpT"),
        "E | OPV 1 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "XpY5UK3kei8"),
        "E | OPV 2 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "YXkDXtYJ6V0"),
        "E | OPV 2 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "ZSaZ4KF8W7z"),
        "E | OPV 3 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "uZ4QQzppZ9X"),
        "E | OPV 3 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "rDvIkiKsg99"),
        "E | IPV 1 | Boys" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "YZgl6t0nMpT"),
        "E | IPV 1 | Girls" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "XpY5UK3kei8"),
        "E | IPV 2 | Boys" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "YXkDXtYJ6V0"),
        "E | IPV 2 | Girls" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "ZSaZ4KF8W7z"),
        "E | Penta 1 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "YZgl6t0nMpT"),
        "E | Penta 1 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "XpY5UK3kei8"),
        "E | Penta 2 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "YXkDXtYJ6V0"),
        "E | Penta 2 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "ZSaZ4KF8W7z"),
        "E | Penta 3 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "uZ4QQzppZ9X"),
        "E | Penta 3 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "rDvIkiKsg99"),
        "E | PCV 1 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "YZgl6t0nMpT"),
        "E | PCV 1 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "XpY5UK3kei8"),
        "E | PCV 2 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "YXkDXtYJ6V0"),
        "E | PCV 2 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "ZSaZ4KF8W7z"),
        "E | PCV 3 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "uZ4QQzppZ9X"),
        "E | PCV 3 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "rDvIkiKsg99"),
        "E | Rota 1 | Boys" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "YZgl6t0nMpT"),
        "E | Rota 1 | Girls" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "XpY5UK3kei8"),
        "E | Rota 2 | Boys" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "YXkDXtYJ6V0"),
        "E | Rota 2 | Girls" to target(dataElement = "jmrkvipyuKe", categoryOptionCombo = "ZSaZ4KF8W7z"),
        "E | MR 1 | Boys" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "YZgl6t0nMpT"),
        "E | MR 1 | Girls" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "XpY5UK3kei8"),
        "E | MR 2 | Boys" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "YXkDXtYJ6V0"),
        "E | MR 2 | Girls" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "ZSaZ4KF8W7z"),
        // F - Vaccinations (24-59m)
        "F | OPV 1 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "HE2t8jZgJyF"),
        "F | OPV 1 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "dPy1vhVwrgg"),
        "F | OPV 2 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "fjSHKUTcsGK"),
        "F | OPV 2 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "IJvuL5SfZae"),
        "F | OPV 3 | Boys" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "XxkAx4GgTCl"),
        "F | OPV 3 | Girls" to target(dataElement = "kqaoGw8lMNX", categoryOptionCombo = "Fm1hWbfzG2T"),
        "F | IPV 1 | Boys" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "HE2t8jZgJyF"),
        "F | IPV 1 | Girls" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "dPy1vhVwrgg"),
        "F | IPV 2 | Boys" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "fjSHKUTcsGK"),
        "F | IPV 2 | Girls" to target(dataElement = "EBfASP4Qie2", categoryOptionCombo = "IJvuL5SfZae"),
        "F | Penta 1 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "HE2t8jZgJyF"),
        "F | Penta 1 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "dPy1vhVwrgg"),
        "F | Penta 2 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "fjSHKUTcsGK"),
        "F | Penta 2 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "IJvuL5SfZae"),
        "F | Penta 3 | Boys" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "XxkAx4GgTCl"),
        "F | Penta 3 | Girls" to target(dataElement = "I4tn1B0EpY7", categoryOptionCombo = "Fm1hWbfzG2T"),
        "F | PCV 1 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "HE2t8jZgJyF"),
        "F | PCV 1 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "dPy1vhVwrgg"),
        "F | PCV 2 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "fjSHKUTcsGK"),
        "F | PCV 2 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "IJvuL5SfZae"),
        "F | PCV 3 | Boys" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "XxkAx4GgTCl"),
        "F | PCV 3 | Girls" to target(dataElement = "YCDtYbxcbyZ", categoryOptionCombo = "Fm1hWbfzG2T"),
        "F | MR 1 | Boys" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "HE2t8jZgJyF"),
        "F | MR 1 | Girls" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "dPy1vhVwrgg"),
        "F | MR 2 | Boys" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "fjSHKUTcsGK"),
        "F | MR 2 | Girls" to target(dataElement = "jKMk0zR0V5f", categoryOptionCombo = "IJvuL5SfZae"),
        // G - Missed opportunities
        "G | Long waiting times" to target(dataElement = "rJ8fKQzh4mE", categoryOptionCombo = "Q3HRYRKQwNt"),
        "G | Unwell child" to target(dataElement = "rJ8fKQzh4mE", categoryOptionCombo = "ktVthTgd1WX"),
        "G | Vaccine stockouts" to target(dataElement = "rJ8fKQzh4mE", categoryOptionCombo = "zuqOib5ufrw"),
        "G | Fear of injection" to target(dataElement = "rJ8fKQzh4mE", categoryOptionCombo = "fTx7gbjOnhA"),
        "G | Need to open multi dose vial" to target(dataElement = "rJ8fKQzh4mE", categoryOptionCombo = "o3dEdaWNdbo"),
        "G | Fear of adverse effect" to target(dataElement = "rJ8fKQzh4mE", categoryOptionCombo = "A0Sk2fnc2EP"),
        "G | Other" to target(dataElement = "rJ8fKQzh4mE", categoryOptionCombo = "FDweGDw4PE1"),
        "G | Caregiver refusal" to target(dataElement = "rJ8fKQzh4mE", categoryOptionCombo = "Y7WmjqnoWmd"),
    )

private fun target(
    dataElement: String,
    categoryOptionCombo: String,
) = Dhis2Target(dataElementUid = dataElement, categoryOptionComboUid = categoryOptionCombo)
