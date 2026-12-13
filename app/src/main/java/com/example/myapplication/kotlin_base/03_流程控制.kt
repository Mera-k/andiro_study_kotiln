package com.example.myapplication.kotlin_base

fun main(){
//    ifDemo(score = 80)
    whenDemo02(50)
}

fun ifDemo(score: Int){
//    if (score >=60){
//        return print("good,$score")
//    }else if (score < 60){
//        return print("bad!!!!,$score")
//    }
    var res =if(score>=60) "good" else "bad"
    println("你的成绩是：$score,结果是：$res")
}

fun whenDemo(difficulty: Int){
    var level = when(difficulty){
        1 -> "简单"
        2,3,4 -> "一般"
        5 -> "困难"
        else -> "输入错误"
    }
    println("选择的难度是：$level")
}
fun whenDemo02(score: Int){
    var level = when{
        score >=80 -> "简单"
        else -> "输入错误"
    }
    println("选择的难度是：$level")
}

fun forDemo(){
//    for (i in 1..10){
//        println(i)
//    }

    //遍历添加步长
    for (i in 1..100 step 10){
        println(i)
    }

    //3.降序
    for (i in 20 downTo 1 step 2){
        println(i)
    }

    //遍历集合
    val questions = listOf("activite","class","buillder","compose")
    for (q in questions){
        println(q)
    }

    for ((index,q) in questions.withIndex() ){
        println("$index------$q")
    }

}


fun whileDemo(){


}