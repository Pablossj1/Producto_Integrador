// Problema 74: Dados 5 números, obtener la cantidad de números primos ingresados.
Algoritmo Problema74
    // Variables
    Definir c, i, j, val Como Entero
    Definir flag Como Logico
    // Arreglos
    Dimension n[5]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer n[i + 1]
    FinPara
    // Proceso
    c <- 0
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        val <- n[i + 1]
        Si val > 1 Entonces
            flag <- Verdadero
            Para j <- 2 Hasta Trunc(val / 2) Con Paso 1 Hacer
                Si val % j == 0 Entonces
                    flag <- Falso
                FinSi
            FinPara
            Si flag Entonces
                c <- c + 1
            FinSi
        FinSi
    FinPara
    // Salida
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
