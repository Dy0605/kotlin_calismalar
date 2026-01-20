package com.example.kotlindersleri.nesne_tabanlı_programlama.paket2

import com.example.kotlindersleri.nesne_tabanlı_programlama.paket1.A

class B:A() {
    override fun fonksiyon(){

        println(varsayilanDegisken)
        println(publicDegisken)
        println(internalDegisken)
        println(protectedDegisken)
    }
}