// Propuesto 59: Cree una matriz A de 2x2, otra B de 2x2 y obtenga una matriz C = A * B (multiplicación matricial).
Algoritmo Propuesto59
    Definir i, j, k Como Entero
    Dimension a[2, 2], b[2, 2], c[2, 2]
    Definir a, b, c Como Real
    Escribir "Ingrese matriz A (2x2):"
    Para i <- 1 Hasta 2 Con Paso 1 Hacer
        Para j <- 1 Hasta 2 Con Paso 1 Hacer
            Escribir Sin Saltar "A[", i, ",", j, "]: "
            Leer a[i, j]
        FinPara
    FinPara
    Escribir "Ingrese matriz B (2x2):"
    Para i <- 1 Hasta 2 Con Paso 1 Hacer
        Para j <- 1 Hasta 2 Con Paso 1 Hacer
            Escribir Sin Saltar "B[", i, ",", j, "]: "
            Leer b[i, j]
        FinPara
    FinPara
    Para i <- 1 Hasta 2 Con Paso 1 Hacer
        Para j <- 1 Hasta 2 Con Paso 1 Hacer
            c[i, j] <- 0
            Para k <- 1 Hasta 2 Con Paso 1 Hacer
                c[i, j] <- c[i, j] + (a[i, k] * b[k, j])
            FinPara
        FinPara
    FinPara
    Escribir ""
    Escribir "Matriz C = A * B:"
    Para i <- 1 Hasta 2 Con Paso 1 Hacer
        Para j <- 1 Hasta 2 Con Paso 1 Hacer
            Escribir Sin Saltar c[i, j], " "
        FinPara
        Escribir ""
    FinPara
FinAlgoritmo
