package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
 val student = Student("John", 18)
 val student2 = Student("John", 18,"ddd")
 println(student.name) // getter
 student2.name = "Ivan" // setter
 //student2.group = "grp2"
println(student2.group)
}
class Student(var name: String, var age: Int) {
    var group: String = "Default" //getter setter
     get() {
        if(field.equals("Default"))
            return field
        else return ""
    } set(value) {
        //
        field = value
    }



   constructor(name_: String, age_: Int, group_: String) : this(name_,age_) {
     this.group = group_
   }
}



