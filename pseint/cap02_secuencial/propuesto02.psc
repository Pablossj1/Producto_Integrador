// Propuesto 2: Cantidad de números enteros incluidos entre dos enteros
Algoritmo Propuesto02
    Definir a, b, cantidad Como Entero
    Escribir "Ingrese el primer número entero (a): "
    Leer a
    Escribir "Ingrese el segundo número entero (b): "
    Leer b
    Si a <> b Entonces
        cantidad <- Abs(b - a) - 1
    SiNo
        cantidad <- 0
    FinSi
    Escribir "Cantidad de números enteros incluidos entre ", a, " y ", b, ": ", cantidad
FinAlgoritmo
