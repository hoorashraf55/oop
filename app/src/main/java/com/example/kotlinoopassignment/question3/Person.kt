
package com.example.kotlinoopassignment.question3

open class Person(
    var name: String,
    var address: String
) {

    override fun toString(): String {
        return "$name($address)"
    }
}
