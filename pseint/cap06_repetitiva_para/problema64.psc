// Problema 64: Calcular suma de la serie s = 1/2 + 2/3 + 3/4 + ... + (n-1)/n.
Algoritmo Problema64
    Definir n, i Como Entero
    Definir s Como Real
    Escribir "Numero: "
    Leer n
    s <- 0
    Para i <- 1 Hasta n - 1 Con Paso 1 Hacer
        s <- s + (i / (i + 1))
    FinPara
    Escribir ""
    Escribir "Suma: ", s
FinAlgoritmo
