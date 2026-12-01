// Problema 42: Dado un rango de números enteros, obtener la cantidad de números enteros que contiene (Mientras).
Algoritmo Problema42
    Definir i, ni, nf, c Como Entero
    Escribir "Num. Inicial: "
    Leer ni
    Escribir "Num. Final: "
    Leer nf
    c <- 0
    i <- ni + 1
    Mientras i < nf Hacer
        c <- c + 1
        i <- i + 1
    FinMientras
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
