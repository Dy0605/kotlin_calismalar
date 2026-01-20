package com.example.kotlindersleri.collections

fun main(){
    val o1 = Ogrenciler(1,"ahmet","11d")
    val o2 = Ogrenciler(2,"ahmet","11")
    val o3 = Ogrenciler(3,"ahmet","11c")

    val ogrencilerListesi = ArrayList<Ogrenciler>()
    ogrencilerListesi.add(o1)
    ogrencilerListesi.add(o2)
    ogrencilerListesi.add(o3)

    for(o in ogrencilerListesi){
        println("No: ${o.ogrencino} Ad: ${o.ad} Sinif: ${o.sinif}")
    }

    //sort - siralama

    println("sayısal küçükten büyüğe")
    val siralama1 = ogrencilerListesi.sortedWith(compareBy({it.ogrencino}))
    for(o in siralama1){
        println("No: ${o.ogrencino} Ad: ${o.ad} Sinif: ${o.sinif}")
    }



    println("sayısal büyükten küçüğe")
    val siralama2 = ogrencilerListesi.sortedWith(compareByDescending({it.ogrencino}))
    for(o in siralama1){
        println("No: ${o.ogrencino} Ad: ${o.ad} Sinif: ${o.sinif}")

    }

    println("metinsel küçükten büyüğe")
    val siralama3 = ogrencilerListesi.sortedWith(compareBy({it.ad}))
    for(o in siralama3) {
        println("No: ${o.ogrencino} Ad: ${o.ad} Sinif: ${o.sinif}")

    }

    println("metinsel küçükten büyüğe")
    val siralama4 = ogrencilerListesi.sortedWith(compareByDescending({it.ad}))
    for(o in siralama4) {
        println("No: ${o.ogrencino} Ad: ${o.ad} Sinif: ${o.sinif}")
    }

    //filtreleme
    println("filtreleme")
    val filtreleme = ogrencilerListesi.filter { it.ogrencino >= 200 }
    for (o in filtreleme) {
        println("No: ${o.ogrencino} Ad: ${o.ad} Sinif: ${o.sinif}")
    }

    println("filtreleme2")
    val filtreleme2 = ogrencilerListesi.filter { it.ad.contains("yz") }
    for (o in filtreleme2) {
        println("No: ${o.ogrencino} Ad: ${o.ad} Sinif: ${o.sinif}")
    }



}
