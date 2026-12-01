// Problema 57: Dado un rango de números enteros, obtener la cantidad de números enteros que contiene (Para).
Algoritmo Problema57
    Definir i, c, ni, nf Como Entero
    Escribir "Num. Inicial: "
    Leer ni
    Escribir "Num. Final: "
    Leer nf
    ni <- ni + 1
    nf <- nf - 1
    c <- 0
    Para i <- ni Hasta nf Con Paso 1 Hacer
        c <- c + 1
    FinPara
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
