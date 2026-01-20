package com.example.kotlindersleri.standart_programlama

fun main(){

    for (i in 1..3){
        println("Döngü1 : $i")
    }

    for (a in 10 .. 20 step 5){
        println("Döngü2 : $a")
    }

    for (b in 20 downTo 10 step 5){
        println("Döngü3 : $b")
    }

    var sayac = 1

    while (sayac < 4) {
        println("Döngü4 : $sayac")
        //sayac = sayac + 1
        //sayac += 1
        sayac++
    }

    for (i in 1..5){
        if (i == 3){
            break
        }
        println("Döngü5 : $i")
    }

    for (i in 1..5){
        if (i == 3){
            continue
        }
        println("Döngü6 : $i")
    }

}