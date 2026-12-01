// Problema 80: Almacene en una matriz de 3x2, 6 números y obtenga la cantidad de pares e impares.
Algoritmo Problema80
    // Variables
    Definir cp, ci, i, j Como Entero
    // Arreglos
    Dimension n[3, 2]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            Escribir Sin Saltar "Numero (", i, ",", j, "): "
            Leer n[i + 1, j + 1]
        FinPara
    FinPara
    // Proceso
    cp <- 0
    ci <- 0
    Para i <- 0 Hasta 2 Con Paso 1 Hacer
        Para j <- 0 Hasta 1 Con Paso 1 Hacer
            Si n[i + 1, j + 1] % 2 == 0 Entonces
                cp <- cp + 1
            SiNo
                ci <- ci + 1
            FinSi
        FinPara
    FinPara
    // Salida
    Escribir ""
    Escribir "Cant. Pares: ", cp
    Escribir "Cant. Impares: ", ci
FinAlgoritmo
