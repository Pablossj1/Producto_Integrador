// Problema 51: Obtenga el cociente y el residuo de una división mediante restas sucesivas (Mientras).
Algoritmo Problema51
    Definir n, d, c, r Como Entero
    Escribir "Numerador: "
    Leer n
    Escribir "Denominador: "
    Leer d
    c <- 0
    Mientras n >= d Hacer
        n <- n - d
        c <- c + 1
    FinMientras
    r <- n
    Escribir ""
    Escribir "Cociente: ", c
    Escribir "Residuo: ", r
FinAlgoritmo
