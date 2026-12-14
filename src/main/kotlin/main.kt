import modul.Gènere
import modul.Persona

fun main() {

    var listaPersona: MutableList<Persona> = mutableListOf()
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

fun añadirPersona(listaPersona: MutableList<Persona>) {
    print("Veo que quieres añadir personas a la lista, dime el nombre: ")
    val nombrePersona = readln()

    print("Ahora dime el apellido: ")
    val apellidoPersona = readln()

    print("Ahora dime el correo electronico: ")
    val correuElectronicPersona = readln()

    print("Ahora dime la edad: ")
    val edatPersona = readln().toInt()

    var menuGenero = """Ahora dime el genero:
        1. Mujer
        2. Hombre
        3. Otro
    """.trimMargin()
    println(menuGenero)
    val respuestaUsuarioGenero = readln()

    val genero: Gènere = when (respuestaUsuarioGenero) {
        "1" -> Gènere.Mujer
        "2" -> Gènere.Hombre
        "3" -> Gènere.Otro
        else -> Gènere.Otro
    }

    val persona = Persona(
        nombrePersona,
        apellidoPersona,
        correuElectronicPersona,
        edatPersona,
        genero
    )

    listaPersona.add(persona)
}

fun listarPersonas(listaPersona: MutableList<Persona>) {

}

fun mirarCorreo(listaPersona: MutableList<Persona>) {

}

fun medianaEdad(listaPersona: MutableList<Persona>) {

}

fun verMenores(listaPersona: MutableList<Persona>) {

}