package com.example.kotlindersleri.collections

fun main(){
    //Dictionary
    val iller = HashMap<Int,String>()
    iller.put(16,"bursa")
    iller.put(34,"istanbul")
    iller[6] = "ankara"
    println(iller)

    val il = iller.get(16)

    iller.put(16,"yeni bursa")
    println(iller)

    println(iller.size)
    println(iller.isEmpty())

    for ((key,value) in iller){
        println("$key: $value")
    }

    for (i in iller){
        println("iller: ${i.value}")
    }

    iller.remove(16)
    println(iller)

    iller.clear()
    println(iller)
}