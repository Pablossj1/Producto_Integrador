// Problema 99: Dado un número, determinar cuántos dígitos tiene. Cree una función para resolver el problema.
Funcion c <- CantidadDigitos(num)
    Definir c Como Entero
    c <- 0
    Mientras num > 0 Hacer
        num <- Trunc(num / 10)
        c <- c + 1
    FinMientras
FinFuncion

Algoritmo Problema99
    // Variables
    Definir n, c Como Entero
    // Entrada
    Escribir Sin Saltar "Numero: "
    Leer n
    // Proceso
    c <- CantidadDigitos(n)
    // Salida
    Escribir ""
    Escribir "Cant. Digitos: ", c
FinAlgoritmo
