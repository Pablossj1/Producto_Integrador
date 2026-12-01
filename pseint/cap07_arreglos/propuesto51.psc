// Propuesto 51: Dados 4 números, almacénelos en un vector, luego obtenga la suma y el promedio de los valores almacenados.
Algoritmo Propuesto51
    Definir i Como Entero
    Definir suma, promedio Como Real
    Dimension v[4]
    Definir v Como Real
    suma <- 0
    Para i <- 1 Hasta 4 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", i, ": "
        Leer v[i]
        suma <- suma + v[i]
    FinPara
    promedio <- suma / 4
    Escribir ""
    Escribir "Suma: ", suma
    Escribir "Promedio: ", promedio
FinAlgoritmo
