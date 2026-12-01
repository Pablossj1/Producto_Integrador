// Problema 79: Ingrese 12 números en un arreglo bidimensional (matriz) de 4x3, y obtenga la suma de cada columna.
Algoritmo Problema79
    // Variables
    Definir s0, s1, s2, i, j Como Entero
    // Arreglos
    Dimension n[4, 3]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        Para j <- 0 Hasta 2 Con Paso 1 Hacer
            Escribir Sin Saltar "Numero (", i, ",", j, "): "
            Leer n[i + 1, j + 1]
        FinPara
    FinPara
    // Proceso
    s0 <- 0
    s1 <- 0
    s2 <- 0
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        s0 <- s0 + n[i + 1, 1]
        s1 <- s1 + n[i + 1, 2]
        s2 <- s2 + n[i + 1, 3]
    FinPara
    // Salida
    Escribir ""
    Escribir "Suma Col. 0: ", s0
    Escribir "Suma Col. 1: ", s1
    Escribir "Suma Col. 2: ", s2
FinAlgoritmo
