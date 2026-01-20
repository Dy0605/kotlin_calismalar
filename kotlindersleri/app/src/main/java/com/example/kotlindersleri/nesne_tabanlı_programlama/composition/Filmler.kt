package com.example.kotlindersleri.nesne_tabanlı_programlama.composition

class Filmler {
    data class Film(val film_id:Int,
                    val film_ad:String, var film_yil:Int,
                    val film_kategori: Kategoriler.Kategori,
                    val film_yonetmen: Yonetmenler.Yonetmen)


}