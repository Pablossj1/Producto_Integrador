// Problema 76: Lea 4 números y almacénelos en un vector llamado «A», y otros 4 números en un vector llamado «B», y determine cuántos números de «A» se encuentran en «B».
Algoritmo Problema76
    // Variables
    Definir c, i, j Como Entero
    // Arreglos
    Dimension a[4]
    Dimension b[4]
    Definir a, b Como Entero
    // Entrada
    Escribir "Arreglo A"
    Escribir "=========="
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer a[i + 1]
    FinPara
    Escribir ""
    Escribir "Arreglo B"
    Escribir "=========="
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer b[i + 1]
    FinPara
    // Proceso
    c <- 0
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        Para j <- 0 Hasta 3 Con Paso 1 Hacer
            Si a[i + 1] == b[j + 1] Entonces
                c <- c + 1
            FinSi
        FinPara
    FinPara
    // Salida
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
