// Propuesto 57: Ingrese 6 números en una matriz de 3x2 y obtenga el promedio aritmético.
Algoritmo Propuesto57
    Definir i, j Como Entero
    Definir suma, promedio Como Real
    Dimension m[3, 2]
    Definir m Como Real
    suma <- 0
    Para i <- 1 Hasta 3 Con Paso 1 Hacer
        Para j <- 1 Hasta 2 Con Paso 1 Hacer
            Escribir Sin Saltar "Matriz[", i, ",", j, "]: "
            Leer m[i, j]
            suma <- suma + m[i, j]
        FinPara
    FinPara
    promedio <- suma / 6
    Escribir ""
    Escribir "Promedio aritmetico: ", promedio
FinAlgoritmo
