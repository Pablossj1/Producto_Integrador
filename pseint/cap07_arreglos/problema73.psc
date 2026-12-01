// Problema 73: Dados 5 números y un divisor, determinar cuantos números múltiplos hay del divisor en los 5 números ingresados.
Algoritmo Problema73
    // Variables
    Definir d, i, c Como Entero
    // Arreglos
    Dimension n[5]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer n[i + 1]
    FinPara
    Escribir Sin Saltar "Divisor: "
    Leer d
    // Proceso
    c <- 0
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        Si n[i + 1] % d == 0 Entonces
            c <- c + 1
        FinSi
    FinPara
    // Salida
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
