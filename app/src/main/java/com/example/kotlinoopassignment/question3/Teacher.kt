
package com.example.kotlinoopassignment.question3

class Teacher(
    name: String,
    address: String
) : Person(name, address) {

    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) {
            return false
        }

        courses.add(course)
        numCourses++

        return true
    }

    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) {
            return false
        }

        courses.remove(course)
        numCourses--

        return true
    }

    override fun toString(): String {
        return "Teacher: ${super.toString()}"
    }
}
