package com.example.kotlindersleri.nesne_tabanlı_programlama

class Araba (var renk : String, var hiz : Int, var calisiyorMu : Boolean) {


    init {
        println("******constructor çalıştı******")
    }

    fun hizlan(kacKm : Int){
        hiz += kacKm
    }

    fun yavasla(kacKm : Int){
        hiz -= kacKm
    }

    fun calistir(){ //side effect : fonksiyon ilesınıfın özelliklerini değiştirebilme
        calisiyorMu = true
        hiz = 5

    }

    fun durdur(){
        calisiyorMu = false
        hiz = 0

    }

    fun bilgiAl (){
        println("Renk : $renk")
        println("Hız : $hiz")
        println("Çalışıyor mu : $calisiyorMu")

    }
}