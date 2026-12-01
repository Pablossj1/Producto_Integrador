// Problema 58: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Para).
Algoritmo Problema58
    Definir i, cp, ni, nf Como Entero
    Escribir "Num. Inicial: "
    Leer ni
    Escribir "Num. Final: "
    Leer nf
    ni <- ni + 1
    nf <- nf - 1
    cp <- 0
    Para i <- ni Hasta nf Con Paso 1 Hacer
        Si i % 2 = 0 Entonces
            cp <- cp + 1
        FinSi
    FinPara
    Escribir ""
    Escribir "Cant. Pares: ", cp
FinAlgoritmo
