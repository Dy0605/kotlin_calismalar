package com.example.kotlindersleri.collections

fun main(){
    //Tanımlama
    val sayilar = ArrayList<Int>()
    val meyveler = ArrayList<String>()

    //veri ekleme
    meyveler.add("elma")
    meyveler.add("muz")
    meyveler.add("kiraz")
    println(meyveler)

    //Güncelleme
    meyveler[1] = "seftali"
    println(meyveler)

    //insert
    meyveler.add(1,"mandalina")
    println(meyveler)

    //okuma işlemi
    println(meyveler[1])
    println(meyveler.get(2))

    println("Boyut: ${meyveler.size}")
    println("Boyut: ${meyveler.count()}")

    println(meyveler.isEmpty())
    println(meyveler.isNotEmpty())

    for (meyve in meyveler){
        println("Sonuç: $meyve")
    }
    for ((indeks,meyve) in meyveler.withIndex()){
        println("Sonuç: $indeks : $meyve")
    }

    meyveler.removeAt(2)
    println(meyveler)

    meyveler.clear()


}