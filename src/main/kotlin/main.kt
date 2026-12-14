import modul.Gènere
import modul.Persona
import kotlin.system.measureTimeMillis

fun main() {

    var listaPersona: MutableList<Persona> = mutableListOf()
    menuPrincipal(listaPersona)

}

fun menuPrincipal(listaPersona: MutableList<Persona>) {
    println()
    val menuPrincipal = """
        Bienvenido al inicio de esta app. que quieres hacer?:
        1. Añadir personas entrevistadas
        2. Listar las personas existentes
        3. Mirar si existe alguien con un correo electronico
        4. calcular la edad media de las personas existentes
        5. Saber las personas menores de edad
        6. Salir
    """.trimIndent()
    var respuestaUsuario: Int?

    do {
        println(menuPrincipal)
        print("Escoge un numero entre el 1 y el 6: ")
        respuestaUsuario = readln().toIntOrNull()
        when(respuestaUsuario) {
            1 -> añadirPersona(listaPersona)
            2 -> listarPersonas(listaPersona)
            3 -> mirarCorreo(listaPersona)
            4 -> medianaEdad(listaPersona)
            5 -> verMenores(listaPersona)
            6 -> break
            else -> {
                println("¡¡¡¡Error, no has puesto un numero de los que te he dicho!!!!")
                menuPrincipal(listaPersona)
            }
        }
    } while (respuestaUsuario != 6)
}

fun añadirPersona(listaPersona: MutableList<Persona>) {
    print("Veo que quieres añadir personas a la lista, dime el nombre: ")
    var nombrePersona = readln()

    print("Ahora dime el apellido: ")
    var apellidoPersona = readln()

    print("Ahora dime el correo electronico: ")
    var correuElectronicPersona = readln()

    var edatPersona: Int?
    do {
        print("Ahora dime la edad: ")
        edatPersona = readln().toIntOrNull()
        if (edatPersona == null) {
            println("Error, has puesto algo que no debe")
        } else {
            println("Edad guardada")
        }
    } while (edatPersona == null)

    var menuGenero = """
        1. Mujer
        2. Hombre
        3. Otro
        Ahora dime el genero: 
    """.trimMargin()
    print(menuGenero)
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

    println("quieres añadir alguna persona mas a la lista?: ")
    var menusino = """
        1. Si
        2. No
        escoge: 
    """.trimIndent()
    print(menusino)
    var respuestausuario = readln().toInt()

    when (respuestausuario) {
        1 -> añadirPersona(listaPersona)
        2 -> print("Como quieras baby, saliendo")
        else -> println("escribe bien lo que se te pide subnormal")
    }
}

fun listarPersonas(listaPersona: MutableList<Persona>) {
    for (i in listaPersona.indices) {
        println("Persona $i: " + listaPersona.get(i))
    }
}

fun mirarCorreo(listaPersona: MutableList<Persona>) {
    for (i in listaPersona.indices) {
        println("Correo persona $i: " + listaPersona.get(i).correuElectronic)
    }
}

fun medianaEdad(listaPersona: MutableList<Persona>) {
    var sumaEdades = 0
    for (persona in listaPersona) {
        sumaEdades += persona.edat
    }
    val media = sumaEdades / listaPersona.size
    println("La media de edad es: $media")
}

fun verMenores(listaPersona: MutableList<Persona>) {
    for (i in listaPersona) {
        if (i.edat < 18) {
            println("Menor: $i ")
        }
    }
}
