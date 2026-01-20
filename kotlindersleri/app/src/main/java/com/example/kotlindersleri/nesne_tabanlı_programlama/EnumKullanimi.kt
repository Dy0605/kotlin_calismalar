package com.example.kotlindersleri.nesne_tabanlı_programlama

fun main(){
    ucretHesapla(124,KonserveBoyut.ORTA)
}
fun ucretHesapla(adet:Int,boyut:KonserveBoyut){
    when(boyut){
        KonserveBoyut.KUCUK -> println("Toplam fiyat : ${adet * 30}")
        KonserveBoyut.ORTA -> println("Toplam fiyat : ${adet * 40}")
        KonserveBoyut.BUYUK -> println("Toplam fiyat : ${adet * 50}")
    }
}