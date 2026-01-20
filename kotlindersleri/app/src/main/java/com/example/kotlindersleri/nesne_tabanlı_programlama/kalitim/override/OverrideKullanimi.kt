package com.example.kotlindersleri.nesne_tabanlı_programlama.kalitim.override

fun main(){
    val hayvan = Hayvan()
    val memeli = Memeli()
    val kedi = Kedi()
    val kopek = Kopek()

    hayvan.sesCikar()//kalıtım yok, kendi sınıfına erişti
    memeli.sesCikar()//kaltım var, üst sınıfın metodunu kullandı
    kedi.sesCikar()//kalıtım var, kendi metodunu kullandı
    kopek.sesCikar()//kaltım var, kendi metodunu kullandı

}