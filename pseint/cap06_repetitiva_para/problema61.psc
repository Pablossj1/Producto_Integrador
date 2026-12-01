// Problema 61: Hallar el cuadrado de un número usando relación N^2 = 1 + 3 + 5 + ... + (2N-1).
Algoritmo Problema61
    Definir i, n, c Como Entero
    Escribir "Numero: "
    Leer n
    c <- 0
    Para i <- 1 Hasta n Con Paso 1 Hacer
        c <- c + (2 * i - 1)
    FinPara
    Escribir ""
    Escribir "Cuadrado: ", c
FinAlgoritmo
