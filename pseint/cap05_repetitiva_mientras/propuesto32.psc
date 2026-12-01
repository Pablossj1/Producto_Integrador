// Propuesto 32: Dado un rango de números enteros (a y b), obtener la cantidad de números pares e impares que contiene el rango, sin considerar los múltiplos de 5.
Algoritmo Propuesto32
    Definir a, b, temp, i, pares, impares Como Entero
    Escribir "Inicio del rango (a): "
    Leer a
    Escribir "Fin del rango (b): "
    Leer b
    Si a > b Entonces
        temp <- a
        a <- b
        b <- temp
    FinSi
    pares <- 0
    impares <- 0
    i <- a
    Mientras i <= b Hacer
        Si i MOD 5 <> 0 Entonces
            Si i MOD 2 = 0 Entonces
                pares <- pares + 1
            SiNo
                impares <- impares + 1
            FinSi
        FinSi
        i <- i + 1
    FinMientras
    Escribir "Cantidad de pares (sin multiplos de 5): ", pares
    Escribir "Cantidad de impares (sin multiplos de 5): ", impares
FinAlgoritmo
