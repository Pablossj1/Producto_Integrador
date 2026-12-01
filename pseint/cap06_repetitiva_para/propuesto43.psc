// Propuesto 43: Dado un rango numérico entero positivo a y b, obtener la suma y la cantidad de los números pares, impares y múltiplos de 3.
Algoritmo Propuesto43
    Definir a, b, temp, i Como Entero
    Definir sumaPares, cantPares, sumaImpares, cantImpares, sumaMult3, cantMult3 Como Entero
    Escribir Sin Saltar "Ingrese inicio del rango (a): "
    Leer a
    Escribir Sin Saltar "Ingrese fin del rango (b): "
    Leer b
    Si a > b Entonces
        temp <- a
        a <- b
        b <- temp
    FinSi
    sumaPares <- 0
    cantPares <- 0
    sumaImpares <- 0
    cantImpares <- 0
    sumaMult3 <- 0
    cantMult3 <- 0
    Para i <- a Hasta b Con Paso 1 Hacer
        Si i MOD 2 = 0 Entonces
            sumaPares <- sumaPares + i
            cantPares <- cantPares + 1
        SiNo
            sumaImpares <- sumaImpares + i
            cantImpares <- cantImpares + 1
        FinSi
        Si i MOD 3 = 0 Entonces
            sumaMult3 <- sumaMult3 + i
            cantMult3 <- cantMult3 + 1
        FinSi
    FinPara
    Escribir ""
    Escribir "Pares       -> Cantidad: ", cantPares, ", Suma: ", sumaPares
    Escribir "Impares     -> Cantidad: ", cantImpares, ", Suma: ", sumaImpares
    Escribir "Multiplos 3 -> Cantidad: ", cantMult3, ", Suma: ", sumaMult3
FinAlgoritmo
