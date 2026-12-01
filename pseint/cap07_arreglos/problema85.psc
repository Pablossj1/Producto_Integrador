// Problema 85: Almacene 9 números en una matriz de 3x3 y obtenga los números ordenados.
Algoritmo Problema85
    // Variables
    Definir tmp, i, j, x, ls Como Entero
    // Arreglos
    Dimension n[3, 3]
    Dimension o[9]
    Definir n, o Como Entero
    // Entrada
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 2 Con Paso 1 Hacer
            Escribir Sin Saltar "Numero (", i, ",", j, "): "
            Leer n[i + 1, j + 1]
        FinPara
    FinPara
    // Proceso
    x <- 1
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 2 Con Paso 1 Hacer
            o[x] <- n[i + 1, j + 1]
            x <- x + 1
        FinPara
    FinPara
    ls <- 9
    Para i <- 0 Hasta ls - 2 Con Paso 1 Hacer
        Para j <- 0 Hasta ls - 2 Con Paso 1 Hacer
            Si o[j + 1] > o[j + 2] Entonces
                tmp <- o[j + 2]
                o[j + 2] <- o[j + 1]
                o[j + 1] <- tmp
            FinSi
        FinPara
    FinPara
    x <- 1
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 2 Con Paso 1 Hacer
            n[i + 1, j + 1] <- o[x]
            x <- x + 1
        FinPara
    FinPara
    // Salida
    Escribir ""
    Escribir "Ordenado"
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 2 Con Paso 1 Hacer
            Escribir "Numero (", i, ",", j, "): ", n[i + 1, j + 1]
        FinPara
    FinPara
FinAlgoritmo
