// Problema 54: Dado un número y su base, determine si el número pertenece a la base ingresada (Mientras).
Algoritmo Problema54
    Definir n, b, d, temp Como Entero
    Definir flag Como Logico
    Definir r Como Cadena
    Escribir "Numero: "
    Leer n
    Escribir "Base: "
    Leer b
    flag <- Verdadero
    temp <- n
    Mientras temp > 0 Hacer
        d <- temp % 10
        temp <- trunc(temp / 10)
        Si d >= b Entonces
            flag <- Falso
            temp <- 0
        FinSi
    FinMientras
    Si flag Entonces
        r <- "BASE CORRECTA"
    SiNo
        r <- "BASE INCORRECTA"
    FinSi
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
