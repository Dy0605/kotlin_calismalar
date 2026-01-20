package com.example.kotlindersleri.nesne_tabanlı_programlama.interface_kullanimi

class ClassA: MyInterface{
    override val degisken: Int = 10

    override fun metod1() {
        println("metod1 çalıştı")
    }

    override fun metod2(): String {
        return "metod 2 çalıştı"
    }

}