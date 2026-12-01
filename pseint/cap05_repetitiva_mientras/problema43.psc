// Problema 43: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Mientras).
Algoritmo Problema43
    Definir i, ni, nf, cp Como Entero
    Escribir "Num. Inicial: "
    Leer ni
    Escribir "Num. Final: "
    Leer nf
    cp <- 0
    i <- ni + 1
    Mientras i < nf Hacer
        Si i % 2 = 0 Entonces
            cp <- cp + 1
        FinSi
        i <- i + 1
    FinMientras
    Escribir ""
    Escribir "Cant. Pares: ", cp
FinAlgoritmo
