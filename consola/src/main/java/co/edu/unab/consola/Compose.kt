package co.edu.unab.consola

fun main() {
    Button(content = {
        Column(content = {
            Text(txt = "Guardar")
            Text(txt = "Hola Mundo")
        })
    })

    Button {
        Column {
            Text(txt = "Guardar")
            Text(txt = "Hola Mundo")
        }
    }
}

fun Text(txt: String) {
    println("Text: $txt")
}

fun Column(content: () -> Unit) {
    println("Inicio Column")
    content()
    println("Fin Column")
}

fun Button(content: () -> Unit) {
    println("Inicio Button")
    content()
    println("Fin Button")
}