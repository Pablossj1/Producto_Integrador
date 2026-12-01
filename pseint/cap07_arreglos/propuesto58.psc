// Propuesto 58: En una matriz de 2x3 ingrese 6 números, multiplique su contenido por un valor K y obtenga la suma de la matriz resultante.
Algoritmo Propuesto58
    Definir i, j Como Entero
    Definir k, suma Como Real
    Dimension m[2, 3]
    Definir m Como Real
    Para i <- 1 Hasta 2 Con Paso 1 Hacer
        Para j <- 1 Hasta 3 Con Paso 1 Hacer
            Escribir Sin Saltar "Matriz[", i, ",", j, "]: "
            Leer m[i, j]
        FinPara
    FinPara
    Escribir Sin Saltar "Valor K: "
    Leer k
    suma <- 0
    Escribir ""
    Escribir "Matriz resultante:"
    Para i <- 1 Hasta 2 Con Paso 1 Hacer
        Para j <- 1 Hasta 3 Con Paso 1 Hacer
            m[i, j] <- m[i, j] * k
            suma <- suma + m[i, j]
            Escribir Sin Saltar m[i, j], " "
        FinPara
        Escribir ""
    FinPara
    Escribir ""
    Escribir "Suma de la matriz resultante: ", suma
FinAlgoritmo
