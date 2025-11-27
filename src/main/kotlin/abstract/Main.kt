package org.example.abstract

import org.example.delegate.Son

fun main() {
    val ivan = Student("Ivan")
    printMessage(ivan)
    printMessage(object : Student("Ivan") {
        override fun printInfo() {
            println("Ivan")
        }
    })
}
fun printMessage(student: Student){
    student.printInfo()
}
open class Student(val name: String){
    open fun printInfo() = println("Name = $name")
}

