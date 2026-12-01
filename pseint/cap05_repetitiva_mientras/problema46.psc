// Problema 46: Dado un número, determinar la cantidad de dígitos pares que contiene (Mientras).
Algoritmo Problema46
    Definir n, d, c Como Entero
    Escribir "Numero: "
    Leer n
    c <- 0
    Mientras n > 0 Hacer
        d <- n % 10
        Si d % 2 = 0 Entonces
            c <- c + 1
        FinSi
        n <- trunc(n / 10)
    FinMientras
    Escribir ""
    Escribir "Cant. Digito pares: ", c
FinAlgoritmo
