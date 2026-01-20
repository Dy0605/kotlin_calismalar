package com.example.kotlindersleri.standart_programlama

fun main(){
    val a = 40
    val b = 50

    val x = 80
    val y = 90

    println("a == b : ${a == b}")
    println("a != b : ${a != b}")
    println("a > b : ${a > b}")
    println("a < b : ${a < b}")
    println("a <= b : ${a <= b}")

    println("a == b && x == y : ${a == b && x == y}") //AND (ve) işlemi yapar
    println("a == b || x == y : ${a == b || x == y}") //OR (veya) işlemi yapar

}