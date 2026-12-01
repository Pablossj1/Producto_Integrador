// Problema 2: Hallar el cociente y el residuo (resto) de dos números enteros.
Algoritmo Problema02
    Definir n1, n2, c, r Como Entero
    Escribir "Numero 1: "
    Leer n1
    Escribir "Numero 2: "
    Leer n2
    c <- trunc(n1 / n2)
    r <- n1 % n2
    Escribir ""
    Escribir "Cociente: ", c
    Escribir "Residuo: ", r
FinAlgoritmo
