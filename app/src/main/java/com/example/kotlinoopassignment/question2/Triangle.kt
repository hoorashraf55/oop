
package com.example.kotlinoopassignment.question2

import kotlin.math.sqrt

class Triangle(
    var side1: Double = 1.0,
    var side2: Double = 1.0,
    var side3: Double = 1.0
) : GeometricObject() {

    fun getArea(): Double {
        if (side1 + side2 <= side3 ||
            side1 + side3 <= side2 ||
            side2 + side3 <= side1
        ) {
            return 0.0
        }

        val s = (side1 + side2 + side3) / 2

        return sqrt(
            s * (s - side1) * (s - side2) * (s - side3)
        )
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}
