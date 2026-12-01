// Problema 70: Dado un número y un divisor, determine cuál es el número múltiplo antecesor al número ingresado.
Algoritmo Problema70
    Definir n, d, i, r Como Entero
    Escribir "Numero: "
    Leer n
    Escribir "Divisor: "
    Leer d
    r <- 0
    Para i <- n - 1 Hasta 1 Con Paso -1 Hacer
        Si i % d = 0 Entonces
            r <- i
            i <- 0
        FinSi
    FinPara
    Escribir ""
    Escribir "Respuesta: ", r
FinAlgoritmo
