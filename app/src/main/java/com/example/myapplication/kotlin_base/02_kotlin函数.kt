package com.example.myapplication.kotlin_base

fun main(){
//    intro()

    println(sum(10,20))

    println(summer(num4 = 20, num3 = 20))

    intero01("你好",12)
    intero01("哈哈哈哈哈",25)
    getUser(name = "dddd", age = 18, city = "yunan")
}




//命名参数
fun getUser(name: String,age: Int,city: String){
    println("name:$name,age:$age,city:$city")
}

// 默认参数
fun intero01(name: String,age: Int){
    println("name:$name,age:$age")
}

//函数表达式
fun summer(num3: Int,num4: Int): Int = num3+num4


//带参数和返回值的
fun sum(num1: Int,num2: Int): Int {
    //其他代码
    return num1+num2
}


//基础函数
fun intro(){
    println("hello doudou")
}