// Problema 72: Dados 5 números, obtener el número mayor.
Algoritmo Problema72
    // Variables
    Definir m, i Como Entero
    // Arreglos
    Dimension n[5]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer n[i + 1]
    FinPara
    // Proceso
    m <- n[1]
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        Si n[i + 1] > m Entonces
            m <- n[i + 1]
        FinSi
    FinPara
    // Salida
    Escribir ""
    Escribir "Mayor: ", m
FinAlgoritmo
