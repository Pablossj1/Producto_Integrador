// Propuesto 54: Ordene 5 números en un vector según la forma que se indique: 'A' (ascendente) o 'D' (descendente).
Algoritmo Propuesto54
    Definir i, j, temp Como Entero
    Definir forma Como Caracter
    Dimension v[5]
    Definir v Como Entero
    Para i <- 1 Hasta 5 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", i, ": "
        Leer v[i]
    FinPara
    Escribir Sin Saltar "Forma de ordenamiento ('A' ascendente / 'D' descendente): "
    Leer forma
    forma <- Mayusculas(forma)
    Para i <- 1 Hasta 4 Con Paso 1 Hacer
        Para j <- 1 Hasta 5 - i Con Paso 1 Hacer
            Si (forma = "A" Y v[j] > v[j + 1]) O (forma = "D" Y v[j] < v[j + 1]) Entonces
                temp <- v[j]
                v[j] <- v[j + 1]
                v[j + 1] <- temp
            FinSi
        FinPara
    FinPara
    Escribir ""
    Escribir Sin Saltar "Vector ordenado:"
    Para i <- 1 Hasta 5 Con Paso 1 Hacer
        Escribir Sin Saltar " ", v[i]
    FinPara
    Escribir ""
FinAlgoritmo
