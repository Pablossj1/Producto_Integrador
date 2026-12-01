// Problema 50: Indicar si un número es cubo perfecto (Armstrong) o no (Mientras).
Algoritmo Problema50
    Definir t, d, s, n Como Entero
    Definir r Como Cadena
    Escribir "Numero: "
    Leer n
    t <- n
    s <- 0
    Mientras t > 0 Hacer
        d <- t % 10
        t <- trunc(t / 10)
        s <- s + d ^ 3
    FinMientras
    Si n = s Entonces
        r <- "CUBO PERFECTO"
    SiNo
        r <- "NO ES CUBO PERFECTO"
    FinSi
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
