package com.example.kotlindersleri.nesne_tabanlı_programlama

fun main(){
    //Nullable - Null safety - Optipnal(Swift)
    var x = "Merhaba"

    var str: String? = null

    str = "Merhaba"

    //Yöntem 1
    println("Yöntem 1 : ${str?.trim()}")

    //Yöntem 2
    println("Yöntem 2 : ${str!!.trim()}")

    //Yöntem 3
    if (str != null){
        println("Yöntem 3 : ${str.trim()}")
    }else{
        println("null")
    }

    //Yöntem 4
    str?.let {
        println("Yöntem 4 : ${str.trim()}")
    }
}