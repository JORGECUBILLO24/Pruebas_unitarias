# Proyecto Calculadora - Pruebas Unitarias y de Interfaz

Este repositorio contiene una aplicación de Android desarrollada nativamente en Kotlin utilizando Jetpack Compose. El objetivo principal del proyecto es demostrar la implementación práctica de una arquitectura limpia separando la lógica de negocio de la interfaz gráfica, y validar su correcto funcionamiento mediante el uso de pruebas automatizadas.

## Características de la Aplicación

La aplicación consiste en una calculadora funcional que permite al usuario interactuar con una interfaz gráfica para realizar las siguientes acciones:
* **Operaciones matemáticas básicas:** Suma, Resta, Multiplicación y División.
* **Manejo de excepciones:** Validación interna para evitar errores como la división por cero.
* **Limpieza de estado:** Funcionalidad para borrar las entradas numéricas y el resultado actual de la pantalla.

## Tecnologías Utilizadas

* **Lenguaje:** Kotlin
* **Framework UI:** Jetpack Compose
* **Entorno de Desarrollo:** Android Studio
* **Pruebas Unitarias:** JUnit 4
* **Pruebas de Interfaz:** Compose UI Test Framework

## Estructura de Pruebas Automatizadas

El proyecto pone un fuerte énfasis en el Aseguramiento de Calidad (QA) a través del testing automatizado, dividido en dos áreas principales:

### 1. Pruebas Unitarias (Lógica de Negocio)
Se encuentran en el directorio `app/src/test/java/`. 
Estas pruebas evalúan exclusivamente la clase `Calculadora.kt` de forma aislada. Aseguran que los algoritmos y cálculos matemáticos (sumar, restar, multiplicar, dividir) retornen los valores exactos esperados sin necesidad de interactuar con la interfaz gráfica ni cargar un emulador. Se incluye una prueba para verificar el manejo de excepciones al intentar dividir por cero.

### 2. Pruebas de Interfaz (UI Tests)
Se encuentran en el directorio `app/src/androidTest/java/`.
Utilizando las reglas de Compose (`createComposeRule`), estas pruebas levantan la pantalla interactiva en un dispositivo o emulador. Validan el flujo completo del usuario simulando acciones físicas:
* Encontrar campos de texto e ingresar números simulados.
* Presionar botones específicos basándose en sus etiquetas de prueba (`testTag`).
* Leer la pantalla para verificar que el texto del resultado coincida con la operación realizada o que los campos se vacíen al presionar el botón de limpiar.

## Instrucciones de Ejecución

Para clonar y ejecutar este proyecto en tu entorno local:

1. Clona el repositorio:
   `git clone https://github.com/JORGECUBILLO24/Pruebas_unitarias.git`
2. Abre el proyecto utilizando Android Studio.
3. Espera a que Gradle sincronice todas las dependencias necesarias.
4. Para correr la aplicación: Selecciona un emulador o dispositivo físico y presiona el botón "Run" (Shift + F10).
5. Para correr las Pruebas Unitarias: Navega a la carpeta `test`, haz clic derecho sobre `CalculadoraTest` y selecciona "Run".
6. Para correr las Pruebas de Interfaz: Enciende tu emulador, navega a la carpeta `androidTest`, haz clic derecho sobre `PantallaCalculadoraTest` y selecciona "Run".
