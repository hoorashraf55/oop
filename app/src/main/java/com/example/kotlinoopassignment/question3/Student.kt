
package com.example.kotlinoopassignment.question3

class Student(
    name: String,
    address: String
) : Person(name, address) {

    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in courses.indices) {
            println("${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        return if (grades.isEmpty()) {
            0.0
        } else {
            grades.average()
        }
    }

    override fun toString(): String {
        return "Student: ${super.toString()}"
    }
}
