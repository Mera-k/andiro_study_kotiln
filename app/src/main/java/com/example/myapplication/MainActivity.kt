//包名
package com.example.myapplication

//导入 需要的工具类，组件/颜色/尺寸
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme


// ComponentActivity 安卓中提供的一个基础类，管理Activity生命周期。
//
class MainActivity : ComponentActivity() {

    // override 是重写 并调用了父类的 onCreate
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //安全间距 安全区
        enableEdgeToEdge()

        //设置页面的内容 写 ComposeUi
        setContent {
            MyApplicationTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
                TestOne()
            }
        }
    }
}


//如果 一个方式是用 Composable 装饰的，那么这个方法中就是用来放ComposableUI结构的
// 像鸿蒙中的 builder
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    //ComposableUI文本组件
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("吴欣珠 love")
    }
}

@Composable
fun  TestOne(){
    val title = "吴欣珠 love "
    val year = "20251212"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp)
            .background(color = Color.Yellow)
    ) {
        Text(
            text = "王旭 $title", fontSize = 20.sp
        )
        Text(
            text = "时间：$year", fontSize = 20.sp
        )
        Text(
            text = "求和：${Sum(1,1000)}", fontSize = 20.sp
        )
    }

}

fun Sum(stat: Int=1,end: Int=100): Int {
    var x = 0
    for (i in stat..end){
        x += i
    }
    return x


}