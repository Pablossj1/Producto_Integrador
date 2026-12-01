// Problema 55: Dado un número entero en base 10, convertir el número a otra base menor que 10 (Mientras).
Algoritmo Problema55
    Definir n, b, d, i, r Como Entero
    Escribir "Numero Base 10: "
    Leer n
    Escribir "Convertir a base: "
    Leer b
    i <- 0
    r <- 0
    Mientras n > 0 Hacer
        d <- n % b
        n <- trunc(n / b)
        i <- i * 10 + d
    FinMientras
    Mientras i > 0 Hacer
        d <- i % 10
        i <- trunc(i / 10)
        r <- r * 10 + d
    FinMientras
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
