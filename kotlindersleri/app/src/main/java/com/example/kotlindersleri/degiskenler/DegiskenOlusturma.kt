package com.example.kotlindersleri.degiskenler

fun main() {
    var ogrenciAdi = "Ahmet"
    var ogrenciyas = 23
    var ogrenciboy = 1.78
    var ogrenciBasharf = "A"
    var ogrenciDevamEdiyorMu = true

    println(ogrenciAdi)
    println(ogrenciyas)
    println(ogrenciboy)
    println(ogrenciBasharf)
    println(ogrenciDevamEdiyorMu)

    var urun_id: Int = 3416
    var urun_adi: String = "Kol Saati"
    var urun_adet: Int = 10
    var urun_fiyat: Double = 100.99
    var urun_tedarikci: String = "Rolex"

    println("urun id: $urun_id")
    println("urun adi: $urun_adi")
    println("urun adet: $urun_adet")
    println("urun fiyat: $urun_fiyat tl")
    println("urun tedarikci: $urun_tedarikci")

    var a = 20
    var b = 10

    println("a = $a  b = $b")
    println(" a + b = ${a + b}")
    println("$a * $b = ${a * b}")


    //Sabitler - Constant
    //Val(kotlin) - let(Switch) - final(java)

    var sayi = 30
    println(sayi)
    sayi = 20
    println(sayi)

    val numara = 40
    println(numara)
    //numara = 50 => değiştirilemez hata alınır

    //Tür dönüşümü - Type Casting
    val i = 48
    val d = 67.67

    //sayısaldan sayısala
    var sonuc1 = i.toDouble()
    println(sonuc1)
    var sonuc2 = d.toInt()
    println(sonuc2)

    //sayısaldan metine
    var sonuc3 = i.toString()
    println(sonuc3)
    var sonuc4 = d.toString()
    println(sonuc4)

    //metinden sayısala
    var yazi = "67.54t"
    //var sonuc5 = yazi.toDouble()

    var sonuc5 = yazi.toDoubleOrNull()


    /*if (sonuc5 != null) {
        println(sonuc5)
    } else {
        println("hatalı dönüşüm")
    }*/

    sonuc5?.let { println(it) } //hata almamak için kullanılır eğer sonuç null ise o kod bloğunu hiç çalıştırmaz

}
