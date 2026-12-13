package com.example.myapplication.kotlin_base

fun main(){
    listDemo01()
}

fun listDemo01(){
    //1.只读列表
    val subject = listOf("aaaa","bbbb","ccccc")
    println(subject[0])
    println(subject.size)
    println(subject.last())

    //2.可变列表
    var subject1 = mutableListOf("aaa","ddd","ccc","sss")
    subject1.add("eeeee")
    subject1.remove("ddd")
    subject1[2] = "wwwwww"
    println(subject1)

}

fun mapDemo(){
    //只读map
    val score = mapOf("aa" to 90,"aadd" to 90)
    println(score.keys)
    println(score.values)

    //可变map
    var score1 = mutableMapOf("dddd" to 100)
    score1["ssssss"] = 10000
    println(score1)

}