package com.example.kotlindersleri.standart_programlama

fun main(){
    val yas = 17
    val isim = "ahmet"

    if (yas >= 18){
        println("reşitsiniz")}
    else{
        println("reşit değilsiniz")}

    if (isim == "ahmet"){
        println("merhaba ahmet")}
    else if (isim == "mehmet"){
        println("merhaba mehmet")}
    else{
        println("tanınmayan kişi")}



    val ka = "admin"
    val sifre = 12345

    if (ka == "admin" && sifre == 12345){
        println("hoşgeldiniz")}
    else{
        println("hatalı giriş")}




    val sayi = 11
    if (sayi == 10 || sayi == 20 ){
        println("sayı 10 veya 20")}
    else {
        println("sayı 10 veya 20 değil")}


    val gun = 3
    when(gun){
        1 -> println("pazartesi")
        2 -> println("salı")
        3 -> println("çarşamba")
        4 -> println("perşembe")
        5 -> println("cuma")
        6 -> println("cumartesi")
        7 -> println("pazar")
        else -> println("böyle bir gün yok")}
}