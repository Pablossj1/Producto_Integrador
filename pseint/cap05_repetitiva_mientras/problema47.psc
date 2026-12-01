// Problema 47: Dado un número, devolver el dígito mayor (Mientras).
Algoritmo Problema47
    Definir n, d, m Como Entero
    Escribir "Numero: "
    Leer n
    m <- 0
    Mientras n > 0 Hacer
        d <- n % 10
        Si d > m Entonces
            m <- d
        FinSi
        n <- trunc(n / 10)
    FinMientras
    Escribir ""
    Escribir "Digito mayor: ", m
FinAlgoritmo
