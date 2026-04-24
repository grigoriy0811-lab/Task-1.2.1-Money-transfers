package org.example

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)

    println("Введите сумму перевода")
    val amount = scanner.nextDouble()

    val maxCommission = 0.0075
    val minCommission = 35.00

    val result = amount * maxCommission
    var difference = 0.00

    if (result <= minCommission) {
        difference = amount - minCommission
        println("Сумма комисии " + minCommission + " рублей")
        println("Перевод " + difference)
    } else {
        result > minCommission
        difference = amount - result
        println("Сумма комиссии " + result + " рублей")
        println("Перевод " + difference)
        }
    }