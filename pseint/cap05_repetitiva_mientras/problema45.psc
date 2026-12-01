// Problema 45: Dado un número, determinar cuántos dígitos tiene (Mientras).
Algoritmo Problema45
    Definir n, c Como Entero
    Escribir "Numero: "
    Leer n
    c <- 0
    Mientras n > 0 Hacer
        n <- trunc(n / 10)
        c <- c + 1
    FinMientras
    Escribir ""
    Escribir "Cant. Digitos: ", c
FinAlgoritmo
