package co.edu.unab.consola

import kotlin.random.Random

fun main() {
    println("** KOTLIN **")

    val userInfo = mutableMapOf<String, Any>(
        "name" to "Xahep Gomez",
        "age" to Random.nextInt(from = 10, until = 55),
        "height" to 1.86,
        "isLogin" to Random.nextBoolean()
    )
    println(printUserInfo(userInfo["name"] as String,
        userInfo["name"] as Int, userInfo["name"] as Double, userInfo["name"] as Boolean
    ))

    val productName = listOf("PC", "Teclado")
    val productPrice = listOf(1000000, 50000)

    val hobbies = mutableListOf("Programar", "Leer", "Jugar")
}


fun printUserInfo(name: String, age: Int, height: Double, isLogin: Boolean) : String {
    var message = "Soy $name y tengo $age años"

    if (age > 18) {
        message += ", soy mayor de edad"
    } else {
        message += ", soy menor de edad"
    }
    return message + heightDescription(height)
}

fun heightDescription(height: Double): String {
    return when {
        height < 1.5 -> " y soy bajo"
        height < 1.8 -> " y soy mediano"
        else -> " y soy alto"
    }
}