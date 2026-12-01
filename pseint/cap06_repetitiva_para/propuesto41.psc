// Propuesto 41: Calcule la suma de los cuadrados y cubos de los N primeros números naturales (1..N).
Algoritmo Propuesto41
    Definir n, i, sumaCuadrados, sumaCubos Como Entero
    Escribir Sin Saltar "Ingrese N: "
    Leer n
    sumaCuadrados <- 0
    sumaCubos <- 0
    Para i <- 1 Hasta n Con Paso 1 Hacer
        sumaCuadrados <- sumaCuadrados + (i * i)
        sumaCubos <- sumaCubos + (i * i * i)
    FinPara
    Escribir ""
    Escribir "Suma de cuadrados: ", sumaCuadrados
    Escribir "Suma de cubos: ", sumaCubos
FinAlgoritmo
