
package com.example.kotlinoopassignment

import android.app.Activity
import android.os.Bundle
import android.util.Log

import com.example.kotlinoopassignment.question1.BankAccount

import com.example.kotlinoopassignment.question2.GeometricObject
import com.example.kotlinoopassignment.question2.Triangle as GeometricTriangle
import com.example.kotlinoopassignment.question2.Rectangle as GeometricRectangle

import com.example.kotlinoopassignment.question3.Student
import com.example.kotlinoopassignment.question3.Teacher

import com.example.kotlinoopassignment.question4.Shape
import com.example.kotlinoopassignment.question4.Rectangle as ShapeRectangle
import com.example.kotlinoopassignment.question4.Triangle as ShapeTriangle

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        question1()
        question2()
        question3()
        question4()
    }

    private fun question1() {
        Log.d("Q1", "========== Question 1 ==========")

        val account = BankAccount("ACC-101", 1000.0)

        Log.d("Q1", account.toString())

        account.deposit(500.0)
        Log.d("Q1", "New balance: ${account.balance}")

        account.withdraw(400.0)
        Log.d("Q1", "New balance: ${account.balance}")

        account.withdraw(2000.0)

        val emptyAccount = BankAccount()
        Log.d("Q1", "Default balance: ${emptyAccount.balance}")
    }

    private fun question2() {
        Log.d("Q2", "========== Question 2 ==========")

        val geometricObject = GeometricObject()

        Log.d("Q2", geometricObject.toString())

        val triangle = GeometricTriangle(3.0, 4.0, 5.0)

        Log.d("Q2", triangle.toString())
        Log.d("Q2", "Triangle Area: ${triangle.getArea()}")
        Log.d("Q2", "Triangle Perimeter: ${triangle.getPerimeter()}")

        val rectangle = GeometricRectangle(
            5.0,
            4.0,
            "Blue",
            true
        )

        Log.d("Q2", rectangle.toString())
        Log.d("Q2", "Rectangle Area: ${rectangle.getArea()}")
        Log.d("Q2", "Rectangle Perimeter: ${rectangle.getPerimeter()}")
        Log.d("Q2", "Color: ${rectangle.color}")
        Log.d("Q2", "Filled: ${rectangle.filled}")
    }

    private fun question3() {
        Log.d("Q3", "========== Question 3 ==========")

        val student = Student("Hoor", "Alexandria")

        student.addCourseGrade("Kotlin", 90)
        student.addCourseGrade("Android", 80)
        student.addCourseGrade("OOP", 100)

        Log.d("Q3", student.toString())
        Log.d("Q3", "Number of Courses: ${student.numCourses}")

        for (i in student.courses.indices) {
            Log.d(
                "Q3",
                "${student.courses[i]}: ${student.grades[i]}"
            )
        }

        Log.d("Q3", "Average Grades: ${student.getAverageGrades()}")

        val teacher = Teacher("Mohamed", "Cairo")

        Log.d("Q3", teacher.toString())

        Log.d("Q3", "Add Kotlin: ${teacher.addCourse("Kotlin")}")
        Log.d("Q3", "Add Android: ${teacher.addCourse("Android")}")
        Log.d("Q3", "Add Kotlin Again: ${teacher.addCourse("Kotlin")}")
        Log.d("Q3", "Remove Kotlin: ${teacher.removeCourse("Kotlin")}")
        Log.d("Q3", "Remove Java: ${teacher.removeCourse("Java")}")

        Log.d("Q3", "Number of Courses: ${teacher.numCourses}")
    }

    private fun question4() {
        Log.d("Q4", "========== Question 4 ==========")

        val shapes: List<Shape> = listOf(
            ShapeRectangle(5, 4, "Blue"),
            ShapeTriangle(6, 3, "Red")
        )

        for (shape in shapes) {
            Log.d("Q4", shape.toString())
            Log.d("Q4", "Area: ${shape.getArea()}")
        }
    }
}
