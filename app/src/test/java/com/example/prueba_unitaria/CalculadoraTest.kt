package com.example.prueba_unitaria

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraTest {

    @Test
    fun verificarSuma() {
        val calculadora = Calculadora()
        val resultado = calculadora.sumar(5, 3)
        assertEquals(8, resultado)
    }

    @Test
    fun verificarResta() {
        val calculadora = Calculadora()
        val resultado = calculadora.restar(10, 4)
        assertEquals(6, resultado)
    }

    @Test
    fun verificarMultiplicacion() {
        val calculadora = Calculadora()
        val resultado = calculadora.multiplicar(3, 4)
        assertEquals(12, resultado)
    }

    @Test
    fun verificarDivision() {
        val calculadora = Calculadora()
        val resultado = calculadora.dividir(20, 5)
        assertEquals(4, resultado)
    }

    @Test(expected = IllegalArgumentException::class)
    fun verificarDivisionPorCero() {
        val calculadora = Calculadora()
        calculadora.dividir(10, 0)
    }


}