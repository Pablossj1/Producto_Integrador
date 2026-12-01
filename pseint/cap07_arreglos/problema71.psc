// Problema 71: Dados 5 números, obtener la suma.
Algoritmo Problema71
    // Variables
    Definir s, i Como Entero
    // Arreglos
    Dimension n[5]
    Definir n Como Entero
    s <- 0
    // Entrada
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer n[i + 1]
    FinPara
    // Proceso
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        s <- s + n[i + 1]
    FinPara
    // Salida
    Escribir ""
    Escribir "Suma: ", s
FinAlgoritmo
