// Problema 101: Dados 5 números, obtener la suma. Cree una función para resolver el problema.
Funcion s <- Sumar(num)
    Definir s, i Como Entero
    s <- 0
    Para i <- 1 Hasta 5 Con Paso 1 Hacer
        s <- s + num[i]
    FinPara
FinFuncion

Algoritmo Problema101
    // Variables
    Definir s, i Como Entero
    // Arreglos
    Dimension n[5]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 4 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer n[i + 1]
    FinPara
    // Proceso
    s <- Sumar(n)
    // Salida
    Escribir ""
    Escribir "Suma: ", s
FinAlgoritmo
