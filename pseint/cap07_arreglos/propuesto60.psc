// Propuesto 60: Cree una matriz de 4x3 y obtenga los números mayores de cada columna.
Algoritmo Propuesto60
    Definir i, j Como Entero
    Definir mayor Como Real
    Dimension m[4, 3]
    Definir m Como Real
    Para i <- 1 Hasta 4 Con Paso 1 Hacer
        Para j <- 1 Hasta 3 Con Paso 1 Hacer
            Escribir Sin Saltar "Matriz[", i, ",", j, "]: "
            Leer m[i, j]
        FinPara
    FinPara
    Escribir ""
    Para j <- 1 Hasta 3 Con Paso 1 Hacer
        mayor <- m[1, j]
        Para i <- 2 Hasta 4 Con Paso 1 Hacer
            Si m[i, j] > mayor Entonces
                mayor <- m[i, j]
            FinSi
        FinPara
        Escribir "Mayor de columna ", j, ": ", mayor
    FinPara
FinAlgoritmo
