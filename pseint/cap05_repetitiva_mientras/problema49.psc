// Problema 49: Dado un número, devuelva el inverso del número (Mientras).
Algoritmo Problema49
    Definir d, n, i Como Entero
    Escribir "Numero: "
    Leer n
    i <- 0
    Mientras n > 0 Hacer
        d <- n % 10
        n <- trunc(n / 10)
        i <- i * 10 + d
    FinMientras
    Escribir ""
    Escribir "Inverso: ", i
FinAlgoritmo
