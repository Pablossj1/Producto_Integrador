// Problema 69: Determine cuántos números primos hay en los primeros N números enteros positivos.
Algoritmo Problema69
    Definir n, c, i, j Como Entero
    Definir flag Como Logico
    Escribir "Numero: "
    Leer n
    c <- 0
    Para i <- 2 Hasta n Con Paso 1 Hacer
        flag <- Verdadero
        Para j <- 2 Hasta trunc(i / 2) Con Paso 1 Hacer
            Si i % j = 0 Entonces
                flag <- Falso
                j <- i
            FinSi
        FinPara
        Si flag Entonces
            c <- c + 1
        FinSi
    FinPara
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
