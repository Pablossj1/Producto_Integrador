// Propuesto 52: Dados 4 números, almacénelos en un vector, obtenga el número mayor y menor.
Algoritmo Propuesto52
    Definir i Como Entero
    Definir mayor, menor Como Real
    Dimension v[4]
    Definir v Como Real
    Para i <- 1 Hasta 4 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", i, ": "
        Leer v[i]
    FinPara
    mayor <- v[1]
    menor <- v[1]
    Para i <- 2 Hasta 4 Con Paso 1 Hacer
        Si v[i] > mayor Entonces
            mayor <- v[i]
        FinSi
        Si v[i] < menor Entonces
            menor <- v[i]
        FinSi
    FinPara
    Escribir ""
    Escribir "Mayor: ", mayor
    Escribir "Menor: ", menor
FinAlgoritmo
