
package com.example.kotlinoopassignment.question2

open class GeometricObject(
    var color: String = "white",
    var filled: Boolean = false
) {

    override fun toString(): String {
        return "Color: $color, Filled: $filled"
    }
}
