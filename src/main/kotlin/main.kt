fun main() {

    menuPrincipal()

}

fun menuPrincipal() {
    println()
    val menuPrincipal = """
        Bienvenido al inicio de esta app. que quieres hacer?:
        1. Añafir personas entrevistadas
        2. Listar las personas existentes
        3. Mirar si existe alguien con un correo electronico
        4. calcular la edad media de las personas existentes
        5. Saber las personas menores de edad
        6. Salir
    """.trimIndent()
    println(menuPrincipal)
    var respuestaUsuario: Int?

    do {
        print("Escoge un numero entre el 1 y el 6: ")
        respuestaUsuario = readln().toIntOrNull()
        when(respuestaUsuario) {
            1 -> añadirPersona()
            2 -> listarPersonas()
            3 -> mirarCorreo()
            4 -> medianaEdad()
            5 -> verMenores()
            6 -> break
            else -> {
                println("¡¡¡¡Error, no has puesto un numero de los que te he dicho!!!!")
                menuPrincipal()
            }
        }
    } while (respuestaUsuario != 6)
}

fun añadirPersona() {}

fun listarPersonas() {}

fun mirarCorreo() {}

fun medianaEdad() {}

fun verMenores() {}