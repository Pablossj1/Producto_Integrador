// Problema 52: Determine si un número es capicúa o no (Mientras).
Algoritmo Problema52
    Definir n, i, d, t Como Entero
    Definir r Como Cadena
    Escribir "Numero: "
    Leer n
    t <- n
    i <- 0
    Mientras t > 0 Hacer
        d <- t % 10
        t <- trunc(t / 10)
        i <- i * 10 + d
    FinMientras
    Si n = i Entonces
        r <- "ES CAPICUA"
    SiNo
        r <- "NO ES CAPICUA"
    FinSi
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
