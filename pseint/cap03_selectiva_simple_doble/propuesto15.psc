// Propuesto 15: Ordenar tres números enteros en forma ascendente y descendente
Algoritmo Propuesto15
    Definir a, b, c, temp Como Entero
    Escribir "Ingrese el primer número entero: "
    Leer a
    Escribir "Ingrese el segundo número entero: "
    Leer b
    Escribir "Ingrese el tercer número entero: "
    Leer c
    Si a > b Entonces
        temp <- a
        a <- b
        b <- temp
    FinSi
    Si a > c Entonces
        temp <- a
        a <- c
        c <- temp
    FinSi
    Si b > c Entonces
        temp <- b
        b <- c
        c <- temp
    FinSi
    Escribir "Ascendente: ", a, ", ", b, ", ", c
    Escribir "Descendente: ", c, ", ", b, ", ", a
FinAlgoritmo
