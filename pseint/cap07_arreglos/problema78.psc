// Problema 78: Ingrese 6 números en un arreglo de dos dimensiones (matriz) de 3x2 y obtenga la suma de los números ingresados.
Algoritmo Problema78
    // Variables
    Definir s, i, j Como Entero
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
    s <- 0
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            s <- s + n[i + 1, j + 1]
        FinPara
    FinPara
    // Salida
    Escribir ""
    Escribir "Suma: ", s
FinAlgoritmo
