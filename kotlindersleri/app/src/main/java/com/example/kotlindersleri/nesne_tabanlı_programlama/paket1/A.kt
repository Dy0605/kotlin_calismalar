package com.example.kotlindersleri.nesne_tabanlı_programlama.paket1

open class A {
    var varsayilanDegisken = 1   // publicle aynı
    public var publicDegisken = 2   //Heryerden erişilebilen
    private var privateDegisken = 3   //Class içerinden erişilebilen
    internal var internalDegisken = 4   //İntellj yapısında modül denen yapıda
    protected var protectedDegisken = 5   //Kalıtım yoluyla erişilebilen

    open fun fonksiyon(){
        println(privateDegisken)
    }
}

