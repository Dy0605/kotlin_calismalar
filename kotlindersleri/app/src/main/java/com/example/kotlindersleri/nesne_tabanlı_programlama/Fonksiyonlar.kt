package com.example.kotlindersleri.nesne_tabanlı_programlama

class Fonksiyonlar {
    fun selamla(){
        //void geri dönüş değeri olmayan
        val sonuc = "Merhaba Ahmet"
        println(sonuc)
    }
    //return geri dönüş değeri olan
    fun selamla2() : String{
        val sonuc = "Merhaba Ahmet"
        return sonuc
    }
    fun selamla3(isim:String){
        val sonuc = "Merhaba $isim"
        println(sonuc)
    }

    fun toplama(sayi1:Int, sayi2:Int) : Int{
        val toplam = sayi1 + sayi2
        return toplam
    }

    //overloading
    fun carpma(sayi1:Int, sayi2:Int) : Int{
        return sayi1 * sayi2
    }

    fun carpma(sayi1:Double, sayi2:Int) : Double{
        return sayi1 * sayi2
    }

    fun carpma(sayi1:Int, sayi2:Double) : Double{
        return sayi1 * sayi2
    }


    fun carpma(sayi1:Double, sayi2:Double) : Double{
        return sayi1 * sayi2
    }

    fun carpma(sayi1:Int, sayi2:Int, isim:String){
        println("İsim : $isim")
        val toplam = sayi1 * sayi2
        println(toplam)
    }
}