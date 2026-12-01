// Problema 83: Ingrese 6 números en una matriz de 3x2 y obtenga el numero mayor ingresado.
Algoritmo Problema83
    // Variables
    Definir m, i, j Como Entero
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
    m <- n[1, 1]
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            Si n[i + 1, j + 1] > m Entonces
                m <- n[i + 1, j + 1]
            FinSi
        FinPara
    FinPara
    // Salida
    Escribir ""
    Escribir "Mayor: ", m
FinAlgoritmo
