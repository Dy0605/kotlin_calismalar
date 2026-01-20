package com.example.kotlindersleri.nesne_tabanlı_programlama

fun main(){
    var bmw = Araba("kırmızı", 160, true)

    /*//okuma
    println(bmw.renk)
    println(bmw.hiz)
    println(bmw.calisiyorMu)
    println("-----------------------------------")
     */

    bmw.bilgiAl()
    bmw.durdur()
    bmw.bilgiAl()


    //değiştirme
    bmw.renk = "Mavi"
    bmw.hiz = 10
    bmw.calisiyorMu = true
    println("-----------------------------------")

    /*println(bmw.renk)
    println(bmw.hiz)
    println(bmw.calisiyorMu)
    println("-----------------------------------")

     */


    val sahin = Araba("Sarı", 0, false)

    sahin.bilgiAl()
    sahin.calistir()
    sahin.bilgiAl()



    /*println(sahin.hiz)
    println(sahin.renk)
    println(sahin.calisiyorMu)
    println("-----------------------------------")

     */





}