package com.example.prueba_unitaria

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.prueba_unitaria.ui.theme.PantallaCalculadora
import org.junit.Rule
import org.junit.Test

class PantallaCalculadoraTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun verificarSuma() {
        composeTestRule.setContent {
            PantallaCalculadora()
        }

        composeTestRule.onNodeWithTag("input1").performTextInput("5")
        composeTestRule.onNodeWithTag("input2").performTextInput("3")
        composeTestRule.onNodeWithTag("btnSumar").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("8")
    }

    @Test
    fun verificarResta() {
        composeTestRule.setContent {
            PantallaCalculadora()
        }

        composeTestRule.onNodeWithTag("input1").performTextInput("10")
        composeTestRule.onNodeWithTag("input2").performTextInput("4")
        composeTestRule.onNodeWithTag("btnRestar").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("6")
    }

    @Test
    fun verificarMultiplicacion() {
        composeTestRule.setContent {
            PantallaCalculadora()
        }

        composeTestRule.onNodeWithTag("input1").performTextInput("3")
        composeTestRule.onNodeWithTag("input2").performTextInput("4")
        composeTestRule.onNodeWithTag("btnMultiplicar").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("12")
    }

    @Test
    fun verificarDivision() {
        composeTestRule.setContent {
            PantallaCalculadora()
        }

        composeTestRule.onNodeWithTag("input1").performTextInput("20")
        composeTestRule.onNodeWithTag("input2").performTextInput("5")
        composeTestRule.onNodeWithTag("btnDividir").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("4")
    }

    @Test
    fun verificarDivisionPorCero() {
        composeTestRule.setContent {
            PantallaCalculadora()
        }

        composeTestRule.onNodeWithTag("input1").performTextInput("10")
        composeTestRule.onNodeWithTag("input2").performTextInput("0")
        composeTestRule.onNodeWithTag("btnDividir").performClick()

        composeTestRule.onNodeWithTag("resultado").assertTextEquals("Error")
    }

    @Test
    fun verificarBotonLimpiar() {
        composeTestRule.setContent {
            PantallaCalculadora()
        }

        // Llenar datos
        composeTestRule.onNodeWithTag("input1").performTextInput("10")
        composeTestRule.onNodeWithTag("input2").performTextInput("20")
        composeTestRule.onNodeWithTag("btnSumar").performClick()
        
        // Verificar que hay un resultado
        composeTestRule.onNodeWithTag("resultado").assertTextEquals("30")

        // Presionar botón Limpiar
        composeTestRule.onNodeWithTag("btnLimpiar").performClick()

        // Verificar que todo está vacío
        composeTestRule.onNodeWithTag("input1").assertTextContains("")
        composeTestRule.onNodeWithTag("input2").assertTextContains("")
        composeTestRule.onNodeWithTag("resultado").assertTextEquals("")
    }
}