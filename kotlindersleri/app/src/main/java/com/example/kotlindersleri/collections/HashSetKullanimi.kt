package com.example.kotlindersleri.collections

fun main(){
    val meyveler = HashSet<String>()

    meyveler.add("elma")
    meyveler.add("muz")
    meyveler.add("kiraz")

    meyveler.add("kirazx")
    println(meyveler)

    println(meyveler.elementAt(1))
    println(meyveler.size)
    println(meyveler.isEmpty())

    for (m in meyveler){
        println("Sonuç: $m")
    }

    for ((i,m) in meyveler.withIndex()) {
        println("$i. meyve: $m")
    }

    meyveler.remove("kirazx")
    println(meyveler)

    meyveler.clear()
    println(meyveler)

}