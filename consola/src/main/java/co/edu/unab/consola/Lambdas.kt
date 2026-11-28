package co.edu.unab.consola

fun main() {
    val myLambda = {
        println("Code 1")
        println("Code 2")
        println("Code 3")
        println("Code 4")
    }
    test(myLambda)

    val mySumLambda : (Int, Int) -> Int = {
        a, b -> a + b
    }


    println(mySumLambda(1, 2))
}

fun test(funcTest : () -> Unit) {
    funcTest()
}
