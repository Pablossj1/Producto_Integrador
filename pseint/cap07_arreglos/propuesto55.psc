// Propuesto 55: Ingrese 6 números en un vector y determine cuántos números repetidos existen.
Algoritmo Propuesto55
    Definir i, j, ocurrencias, valoresDistintosRepetidos, totalRepeticiones Como Entero
    Dimension v[6]
    Definir v Como Entero
    Dimension contado[6]
    Definir contado Como Logico
    Para i <- 1 Hasta 6 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", i, ": "
        Leer v[i]
        contado[i] <- Falso
    FinPara
    valoresDistintosRepetidos <- 0
    totalRepeticiones <- 0
    Para i <- 1 Hasta 6 Con Paso 1 Hacer
        Si NO contado[i] Entonces
            ocurrencias <- 1
            Si i < 6 Entonces
                Para j <- i + 1 Hasta 6 Con Paso 1 Hacer
                    Si v[j] = v[i] Entonces
                        ocurrencias <- ocurrencias + 1
                        contado[j] <- Verdadero
                    FinSi
                FinPara
            FinSi
            Si ocurrencias > 1 Entonces
                valoresDistintosRepetidos <- valoresDistintosRepetidos + 1
                totalRepeticiones <- totalRepeticiones + (ocurrencias - 1)
            FinSi
        FinSi
    FinPara
    Escribir ""
    Escribir "Cantidad de valores distintos que se repiten: ", valoresDistintosRepetidos
    Escribir "Total de repeticiones excedentes: ", totalRepeticiones
FinAlgoritmo
