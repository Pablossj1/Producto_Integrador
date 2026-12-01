// Propuesto 31: Obtener el factorial de un número (1 * 2 * ... * N) usando Mientras.
Algoritmo Propuesto31
    Definir n, i, fact Como Entero
    Escribir "Numero N: "
    Leer n
    Si n < 0 Entonces
        Escribir "El factorial no esta definido para numeros negativos."
    SiNo
        fact <- 1
        i <- 1
        Mientras i <= n Hacer
            fact <- fact * i
            i <- i + 1
        FinMientras
        Escribir "Factorial de ", n, ": ", fact
    FinSi
FinAlgoritmo
