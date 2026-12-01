// Propuesto 39: Dados 2 números, obtener el MCD (máximo común divisor) usando el método de Euclides (divisiones sucesivas).
Algoritmo Propuesto39
    Definir a, b, x, y, r Como Entero
    Escribir "Primer numero: "
    Leer a
    Escribir "Segundo numero: "
    Leer b
    x <- Abs(a)
    y <- Abs(b)
    Mientras y <> 0 Hacer
        r <- x MOD y
        x <- y
        y <- r
    FinMientras
    Escribir "MCD (Euclides): ", x
FinAlgoritmo
