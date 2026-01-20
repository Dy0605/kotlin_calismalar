package com.example.kotlindersleri.ileri

fun main(){
    //1 compile error
    val x = 10
    //x=300

    //2 exception: runtime error
    val a = 10
    val b = 0

    try {
        println("sonuç: ${a / b}")
    }catch (e:Exception){
        println("Sayi sifira bolunemez")
    }

}