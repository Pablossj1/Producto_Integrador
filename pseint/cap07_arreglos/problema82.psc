// Problema 82: Dado la matriz A de 2x2, la matriz B de 2x2; obtenga la suma de dichas matriz.
Algoritmo Problema82
    // Variables
    Definir i, j Como Entero
    // Arreglos
    Dimension a[2, 2]
    Dimension b[2, 2]
    Dimension c[2, 2]
    Definir a, b, c Como Entero
    // Entrada
    Escribir "Arreglos A:"
    Escribir "==========="
    Para i <- 0 Hasta 1 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            Escribir Sin Saltar "Numero (", i, ",", j, "): "
            Leer a[i + 1, j + 1]
        FinPara
    FinPara
    Escribir ""
    Escribir "Arreglos B:"
    Escribir "==========="
    Para i <- 0 Hasta 1 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            Escribir Sin Saltar "Numero (", i, ",", j, "): "
            Leer b[i + 1, j + 1]
        FinPara
    FinPara
    // Proceso
    Para i <- 0 Hasta 1 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            c[i + 1, j + 1] <- a[i + 1, j + 1] + b[i + 1, j + 1]
        FinPara
    FinPara
    // Salida
    Escribir ""
    Escribir "Arreglos C:"
    Escribir "==========="
    Para i <- 0 Hasta 1 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            Escribir "Numero (", i, ",", j, "): ", c[i + 1, j + 1]
        FinPara
    FinPara
FinAlgoritmo
