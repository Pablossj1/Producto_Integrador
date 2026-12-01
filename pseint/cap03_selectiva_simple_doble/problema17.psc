// Problema 17: Dado un número, devolver el doble si el número no es par; caso contrario, el triple.
Algoritmo Problema17
    Definir n, r Como Entero
    Escribir "Numero: "
    Leer n
    Si NO(n % 2 = 0) Entonces
        r <- n * 2
    SiNo
        r <- n * 3
    FinSi
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
