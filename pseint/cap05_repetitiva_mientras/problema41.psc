// Problema 41: Obtener la suma de los primeros N números naturales positivos (Mientras).
Algoritmo Problema41
    Definir i, n, s Como Entero
    Escribir "Numero: "
    Leer n
    i <- 1
    s <- 0
    Mientras i <= n Hacer
        s <- s + i
        i <- i + 1
    FinMientras
    Escribir ""
    Escribir "Suma: ", s
FinAlgoritmo
