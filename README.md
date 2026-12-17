# Tres en Raya (Tic-Tac-Toe) — Edición Java & JavaFX

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Tests](https://github.com/draexx/tres-en-raya-java/actions/workflows/tests.yml/badge.svg)](https://github.com/draexx/tres-en-raya-java/actions/workflows/tests.yml)
[![Codacy Badge](https://app.codacy.com/project/badge/Grade/1970fe70ec26472bae0df79ff6686950)](https://app.codacy.com/gh/draexx/tres-en-raya-java/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Release](https://img.shields.io/github/v/release/draexx/tres-en-raya-java)](https://github.com/draexx/tres-en-raya-java/releases)

Implementación orientada a objetos del clásico juego **Tres en Raya**, desarrollada en **Java** con interfaz gráfica en **JavaFX**, pruebas unitarias en **JUnit 5** y gestión de construcción con **Gradle**.

> **Nota pedagógica:** Este repositorio forma parte de una serie comparativa de Programación Orientada a Objetos (POO). Puedes consultar la implementación equivalente en Python (consola + Tkinter) en [draexx/TresEnRaya](https://github.com/draexx/TresEnRaya).

## Conceptos de POO Aplicados

* **Encapsulamiento e inmutabilidad:** Uso de `record` (`Coordenada`) y `enum` (`Simbolo`, `EstadoPartida`) para garantizar estados válidos en tiempo de compilación.
* **Herencia y Polimorfismo:** Jerarquía de `Jugador` (`JugadorHumano` y `JugadorCPU`).
* **Patrón Strategy:** Desacoplamiento de la inteligencia artificial mediante la interfaz `EstrategiaCPU` (`EstrategiaAleatoria` para modo fácil y `EstrategiaMinimax` para modo difícil).
* **Arquitectura desacoplada:** El paquete `model` no tiene ninguna dependencia de `javafx`, permitiendo probar toda la lógica mediante JUnit 5.

## Códigos de posición

El modelo también acepta los códigos de casilla del proyecto original (`SI`, `SC`, `SD`, `CI`, `CC`, `CD`, `II`, `IC`, `ID`) mediante `Coordenada.desdeCodigo("CC")`.

## Modos de Juego

* **Dos jugadores:** Partida local por turnos entre dos personas.
* **Contra CPU:** Juegas con `X` frente a la computadora (`O`):
  * **Fácil:** Movimientos aleatorios sobre casillas disponibles.
  * **Difícil:** Algoritmo **Minimax** con poda alfa-beta (juego óptimo).

## Requisitos

* **JDK 17** o superior (recomendado **JDK 21**).
* No requiere instalar Gradle ni JavaFX manualmente; el proyecto incluye *Gradle Wrapper* (`./gradlew`).

## Cómo Ejecutar

```bash
# Clonar el repositorio
git clone https://github.com/draexx/tres-en-raya-java.git
cd tres-en-raya-java

# Ejecutar la interfaz gráfica
./gradlew run

# Ejecutar pruebas unitarias
./gradlew test

# Generar distribución ejecutable
./gradlew installDist
```

## Licencia

Distribuido bajo la licencia **MIT**. Consulta el archivo `LICENSE` para más información.
