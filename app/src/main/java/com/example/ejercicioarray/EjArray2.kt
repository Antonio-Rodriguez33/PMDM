package com.example.ejercicioarray

class EjArray2 {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val numeros = arrayOf(1, 2, 3, 4, 5)

            print("Introduce un numero: ")
            var entrada = readln().toInt()

            print(coincide(numeros, entrada))
        }

        fun coincide (numeros: Array<Int>, entrada: Int): Boolean {
            if (numeros.contains(entrada)) {
                return true
            } else {
                return false
            }
        }
    }

}