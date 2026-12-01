// Problema 84: Ingrese 6 números en una matriz de 3x2 y ordene los números de cada columna.
Algoritmo Problema84
    // Variables
    Definir tmp, i, j, ls Como Entero
    // Arreglos
    Dimension n[3, 2]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            Escribir Sin Saltar "Numero (", i, ",", j, "): "
            Leer n[i + 1, j + 1]
        FinPara
    FinPara
    // Proceso
    ls <- 2
    Para i <- 0 Hasta ls - 1 Con Paso 1 Hacer
        Para j <- 0 Hasta ls - 1 Con Paso 1 Hacer
            Si n[j + 1, 1] > n[j + 2, 1] Entonces
                tmp <- n[j + 1, 1]
                n[j + 1, 1] <- n[j + 2, 1]
                n[j + 2, 1] <- tmp
            FinSi
            Si n[j + 1, 2] > n[j + 2, 2] Entonces
                tmp <- n[j + 1, 2]
                n[j + 1, 2] <- n[j + 2, 2]
                n[j + 2, 2] <- tmp
            FinSi
        FinPara
    FinPara
    // Salida
    Escribir ""
    Escribir "Ordenado por columnas"
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            Escribir "Numero (", i, ",", j, "): ", n[i + 1, j + 1]
        FinPara
    FinPara
FinAlgoritmo
