
package com.example.kotlinoopassignment.question4

class Triangle(
    var base: Int,
    var height: Int,
    color: String
) : Shape(color) {

    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle: base = $base, height = $height, area = ${getArea()}, color = $color"
    }
}
