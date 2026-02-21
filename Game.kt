class Game {
    private var puntaje = 0
    private val rondasTotales = 2
    private val preguntasPorRonda = 5
    private val baseDeDatos = QuestionDataBase()

    fun iniciar() {
        var jugarDeNuevo = true
        while (jugarDeNuevo) {
            puntaje = 0
            println("==================================================")
            println("Pon a prueba tu conocimiento.")
            println("Reglas: Tienes 2 intentos por pregunta. Son $rondasTotales rondas en total.")
            println("==================================================")

            val totalPreguntasNecesarias = rondasTotales * preguntasPorRonda
            val preguntasPorJugar = baseDeDatos.getRandomQuestions(totalPreguntasNecesarias).chunked(preguntasPorRonda)

            for (rondaActual in 1..rondasTotales) {
                println("\n--- INICIANDO RONDA $rondaActual ---")

                val preguntasDeEstaRonda = preguntasPorJugar[rondaActual - 1]

                jugarRonda(preguntasDeEstaRonda)

                if (rondaActual < rondasTotales) {
                    println("\nTu puntuación actual es: $puntaje")
                    print("¿Deseas continuar a la siguiente ronda? (S/N): ")
                    val entradaUsuario = readlnOrNull()?.uppercase()
                    if (entradaUsuario != "S") {
                        println("\nFinalizando juego actual.")
                        break
                    }
                }
            }

            println("\n==================================================")
            println("--- FIN DEL JUEGO ---")
            println("Tu puntuación final es: $puntaje")
            println("==================================================")

            print("\n¿Deseas jugar otra partida? (S/N): ")
            val reinicio = readlnOrNull()?.uppercase()
            if (reinicio != "S") {
                jugarDeNuevo = false
                println("\nTerminando juego...")
            }
        }
    }

    private fun jugarRonda(preguntasDeRonda: List<Question>) {
        for (indicePregunta in preguntasDeRonda.indices) {
            val preguntaActual = preguntasDeRonda[indicePregunta]
            println("\nPregunta ${indicePregunta + 1}: ${preguntaActual.text}")

            for (indiceOpcion in preguntaActual.options.indices) {
                val opcion = preguntaActual.options[indiceOpcion]
                println("  ${indiceOpcion + 1}. $opcion")
            }

            var intentos = 0
            var respuestaCorrecta = false

            while (intentos < 2 && !respuestaCorrecta) {
                print("Elige una opción (1-${preguntaActual.options.size}): ")
                val entrada = readlnOrNull()?.toIntOrNull()

                if (entrada != null && entrada in 1..preguntaActual.options.size) {
                    val indiceSeleccionado = entrada - 1

                    // Comprobamos con la propiedad original correctAnswerIndex
                    if (indiceSeleccionado == preguntaActual.correctAnswerIndex) {
                        println("¡Correcto!")
                        if (intentos == 0) {
                            puntaje += 10
                        } else {
                            puntaje += 5
                        }
                        respuestaCorrecta = true
                    } else {
                        intentos++
                        if (intentos < 2) {
                            println("Error. 1 intento restante.")
                        } else {
                            val respuesta = preguntaActual.options[preguntaActual.correctAnswerIndex]
                            println("Incorrecto. No hay más intentos.")
                            println("La respuesta correcta era: ${preguntaActual.correctAnswerIndex + 1}. $respuesta")
                        }
                    }
                } else {
                    println("Opción inválida. Ingresa un número del 1 al ${preguntaActual.options.size}.")
                }
            }
        }
    }
}