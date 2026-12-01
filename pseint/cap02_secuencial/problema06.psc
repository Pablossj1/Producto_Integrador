// Problema 6: Dado un número de 5 dígitos, devolver el número en orden inverso.
Algoritmo Problema06
    Definir n, ni, r Como Entero
    Escribir "Numero: "
    Leer n
    r <- n % 10
    n <- trunc(n / 10)
    ni <- r * 10

    r <- n % 10
    n <- trunc(n / 10)
    ni <- (ni + r) * 10

    r <- n % 10
    n <- trunc(n / 10)
    ni <- (ni + r) * 10

    r <- n % 10
    n <- trunc(n / 10)
    ni <- (ni + r) * 10

    ni <- ni + n
    Escribir ""
    Escribir "Inverso: ", ni
FinAlgoritmo
