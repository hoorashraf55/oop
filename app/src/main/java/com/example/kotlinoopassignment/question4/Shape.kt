
package com.example.kotlinoopassignment.question4

abstract class Shape(
    var color: String
) {

    abstract fun getArea(): Double

    override fun toString(): String {
        return "Shape: color = $color, area = ${getArea()}"
    }
}
