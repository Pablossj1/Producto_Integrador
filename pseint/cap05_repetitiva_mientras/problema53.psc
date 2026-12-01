// Problema 53: Dado un número, determine si se trata de un número primo (Mientras).
Algoritmo Problema53
    Definir n, i Como Entero
    Definir flag Como Logico
    Definir r Como Cadena
    Escribir "Numero: "
    Leer n
    flag <- Verdadero
    i <- 2
    Mientras i <= trunc(n / 2) Hacer
        Si n % i = 0 Entonces
            flag <- Falso
            i <- n
        FinSi
        i <- i + 1
    FinMientras
    Si flag Y n > 1 Entonces
        r <- "ES PRIMO"
    SiNo
        r <- "NO ES PRIMO"
    FinSi
    Escribir ""
    Escribir "Respuesta: ", r
FinAlgoritmo
