package com.example.ejercicioarray

class EjArray1 {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val numeros = arrayOf(1, 2, 3, 4, 5)

            print("Introduce un numero: ")
            var entrada = readln().toInt()

            for ( i  in numeros) {
                while(!numeros.contains(entrada)) {
                    println("Ese número no está en el array")
                    print("Prueba de nuevo: ")
                    entrada = readln().toInt()
                }
            }
            print("Acertaste")
        }
    }

}