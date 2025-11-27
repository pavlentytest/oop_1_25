package org.example.inheritance
class ECar{
    class Wheel(val material: String, val type: String) {
        fun printInfo(){
            println("material: $material  type: $type")
        }
    }
}
fun main() {
    val wheel = ECar.Wheel("","")
}



fun interface Calc {
    fun calc(a: Int, b: Int): Int
}
fun main5() {
    val calc = object : Calc {
        override fun calc(a: Int, b: Int): Int {
            return a+b
        }
    }
    val calc2 = Calc { a, b -> a + b }
}





fun main3() {
    val movable = object: Movable{
        override fun move() {

        }
    }
    movable.move()

    val switch = object: Switchable{
        override fun switchOn() {
        }
        override fun switchOff() {
        }
    }
}


class Lamp : Switchable, Movable {
    override fun switchOn() { }
    override fun switchOff() { }
    override fun move() { }
}

interface Switchable {
    fun switchOn()
    fun switchOff()
    fun ttt() {
        //agadfgadfg
    }
}
interface Movable {
    fun move()
}





abstract class AbstractCar {
    abstract fun drive()
}
class Car : AbstractCar() {
    override fun drive() {
        //
    }
}











data class City(var alias: String) {
    override fun toString(): String {
        return "..."
    }
}

fun main2() {

    val msk = City("Msk")
    println(msk) // toString()


    val barsik = Cat()
    println(barsik.name)
    barsik.age = 3
    println(barsik.age)
    barsik.makeSound()
    barsik.doMove("Run")
}


class Cat : Animal() {
    override fun makeSound() {
        println("I am Cat. Mau!")
    }
    fun doMove(str: String) {
        println(str)
    }
}

open class Animal {
    var name: String = "Default name"
    var age: Int = 0
    open fun makeSound() {
        println("$name is sound")
    }
    open fun doMove() {
        println("$name is moving...")
    }
}
