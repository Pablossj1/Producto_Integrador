// Propuesto 47: Calcule la suma de la serie: s = 1/0! + x/1! + x^2/2! + ... + x^n/n! (ingresar x y n).
Algoritmo Propuesto47
    Definir n, i Como Entero
    Definir x, s, pot, fact Como Real
    Escribir Sin Saltar "Ingrese x: "
    Leer x
    Escribir Sin Saltar "Ingrese n: "
    Leer n
    s <- 1
    pot <- 1
    fact <- 1
    Para i <- 1 Hasta n Con Paso 1 Hacer
        pot <- pot * x
        fact <- fact * i
        s <- s + (pot / fact)
    FinPara
    Escribir ""
    Escribir "Suma de la serie (s): ", s
FinAlgoritmo
