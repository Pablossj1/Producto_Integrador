// Propuesto 56: Ingrese 6 números en una matriz de 3x2 y obtenga la suma de cada fila.
Algoritmo Propuesto56
    Definir i, j Como Entero
    Definir sumaFila Como Real
    Dimension m[3, 2]
    Definir m Como Real
    Para i <- 1 Hasta 3 Con Paso 1 Hacer
        Para j <- 1 Hasta 2 Con Paso 1 Hacer
            Escribir Sin Saltar "Matriz[", i, ",", j, "]: "
            Leer m[i, j]
        FinPara
    FinPara
    Escribir ""
    Para i <- 1 Hasta 3 Con Paso 1 Hacer
        sumaFila <- 0
        Para j <- 1 Hasta 2 Con Paso 1 Hacer
            sumaFila <- sumaFila + m[i, j]
        FinPara
        Escribir "Suma fila ", i, ": ", sumaFila
    FinPara
FinAlgoritmo
