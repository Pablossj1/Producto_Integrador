// Problema 44: Obtener la cantidad de los primeros N números múltiplos de 5 (Mientras).
Algoritmo Problema44
    Definir i, n, c Como Entero
    Escribir "Numero: "
    Leer n
    c <- 0
    i <- 1
    Mientras i <= n Hacer
        Si i % 5 = 0 Entonces
            c <- c + 1
        FinSi
        i <- i + 1
    FinMientras
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
