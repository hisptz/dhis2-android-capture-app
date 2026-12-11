package org.dhis2.mobile.omrocr.ui.camera

import kotlin.math.max
import kotlin.math.sqrt

/** A phone main camera's focal length as a share of the photo's longest side (about 26 mm equivalent). */
private const val FOCAL_SHARE_OF_LONGEST_SIDE = 0.75

/** Width / height of the paper rectangle whose photographed corners these are, undoing the tilt (Zhang & He); null if degenerate. */
internal fun rectangleAspect(
    topLeft: Pair<Double, Double>,
    topRight: Pair<Double, Double>,
    bottomRight: Pair<Double, Double>,
    bottomLeft: Pair<Double, Double>,
    imageWidth: Int,
    imageHeight: Int,
): Double? {
    val m1 = topLeft.homogeneous()
    val m2 = topRight.homogeneous()
    val m3 = bottomLeft.homogeneous()
    val m4 = bottomRight.homogeneous()
    val k2 = m1.cross(m4).dot(m3) / m2.cross(m4).dot(m3)
    val k3 = m1.cross(m4).dot(m2) / m3.cross(m4).dot(m2)
    val across = m2.times(k2).minus(m1)
    val down = m3.times(k3).minus(m1)

    val focal = FOCAL_SHARE_OF_LONGEST_SIDE * max(imageWidth, imageHeight)
    val centreX = imageWidth / 2.0
    val centreY = imageHeight / 2.0

    fun DoubleArray.squaredLengthOnPaper(): Double {
        val x = (this[0] - centreX * this[2]) / focal
        val y = (this[1] - centreY * this[2]) / focal
        return x * x + y * y + this[2] * this[2]
    }
    return sqrt(across.squaredLengthOnPaper() / down.squaredLengthOnPaper()).takeIf { it.isFinite() && it > 0 }
}

private fun Pair<Double, Double>.homogeneous() = doubleArrayOf(first, second, 1.0)

private fun DoubleArray.cross(o: DoubleArray) =
    doubleArrayOf(this[1] * o[2] - this[2] * o[1], this[2] * o[0] - this[0] * o[2], this[0] * o[1] - this[1] * o[0])

private fun DoubleArray.dot(o: DoubleArray) = this[0] * o[0] + this[1] * o[1] + this[2] * o[2]

private fun DoubleArray.times(factor: Double) = DoubleArray(size) { this[it] * factor }

private fun DoubleArray.minus(o: DoubleArray) = DoubleArray(size) { this[it] - o[it] }
