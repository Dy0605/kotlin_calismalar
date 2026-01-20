package com.example.kotlindersleri.nesne_tabanlı_programlama

fun main(){
    val f = Fonksiyonlar()

    f.selamla()

    val gelenSonuc = f.selamla2()
    println("gelenSonuc : $gelenSonuc")

    f.selamla3("zeynep")

    f.carpma(6,6,"zeynep")
}