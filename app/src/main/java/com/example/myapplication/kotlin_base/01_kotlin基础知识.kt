package com.example.myapplication.kotlin_base

fun main(){

}


//模板字符串
fun demo05(){
    val name = "jack"
    val age = 20

    val s1 = "name:$name,age:$age"
    val s2 = "name:$name,age:${age+3}"
    //多行字符串
    val s3 = """
        name:$name
        age:$age
    """.trimIndent()
}



//类型的转换
fun demo04(){
    val str = "123"
    val num = str.toInt()
    println(str)
    println(num)

}

//类型推断
fun demo03(){
    val count = 16
    val name = "乖乖"
    val level= "8"
    val isLogin = true
}



// 数据类型
fun demo02(){
    val i: Int = 520
    val l: Long = 14L //时间戳 常用
    val d: Double = 3.14
    val f: Float = 3.14f
    val b: Boolean = true
    val c: Char = 'D'
    val s: String = "豆豆"
    print("$i" + "$s");
}



//常量变量
fun demo01(){
    val name = "你好"

    var age = 25
    age =26
    print("$name"+":"+"$age");
}

//打印输出
fun log(){
    //普通
    print("hello,my wife")
    //换行
    println("my love")
}