package com.example.kotlindersleri.nesne_tabanlı_programlama.composition


fun main(){
    val k1 = Kategoriler.Kategori(1,"Dram")
    val k2 = Kategoriler.Kategori(2,"Komedi")
    val k3 = Kategoriler.Kategori(3,"Bilim Kurgu")

    val y1 = Yonetmenler.Yonetmen(1,"Quentin Tarantino")
    val y2 = Yonetmenler.Yonetmen(2,"Christopher Nolan")
    val y3 = Yonetmenler.Yonetmen(3,"Steven Spielberg")

    val f1 = Filmler.Film(1,"Django",2013,k1,y2)
    val f2 = Filmler.Film(2,"Inception",2010,k1,y2)

    println("Film id : ${f1.film_id}")
    println("Film ad : ${f1.film_ad}")
    println("Film yil : ${f1.film_yil}")
    println("Film kategori : ${f1.film_kategori.kategori_ad}")
    println("Film yönetmen : ${f1.film_yonetmen.yonetmen_ad}")
}