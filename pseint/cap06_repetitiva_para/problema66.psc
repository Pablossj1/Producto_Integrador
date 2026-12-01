// Problema 66: Hallar cuántos múltiplos de M hay en un rango de números enteros.
Algoritmo Problema66
    Definir ni, nf, nm, c, i Como Entero
    Escribir "Num. Inicial: "
    Leer ni
    Escribir "Num. Final: "
    Leer nf
    Escribir "Num. Multiplo: "
    Leer nm
    c <- 0
    Para i <- ni Hasta nf Con Paso 1 Hacer
        Si i % nm = 0 Entonces
            c <- c + 1
        FinSi
    FinPara
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
