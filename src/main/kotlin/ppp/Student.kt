package org.example.ppp

class Student<T>(val idNumZ: T, val name: String) {
    fun setMark(t: T) {

    }
}

fun main() {
    val ivan = Student<Int>(111, "Ivan")
    val petr = Student<Int>(222, "Petr")
    val olga = Student<String>("T222","Olga")

}