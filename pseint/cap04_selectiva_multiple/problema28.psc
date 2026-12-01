// Problema 28: Dados dos números enteros y un operador (+, -, * y /), devolver la operación de los dos números.
Algoritmo Problema28
    Definir op Como Caracter
    Definir n1, n2, r Como Entero
    Escribir "Operacion: "
    Leer op
    Escribir "Numero 1: "
    Leer n1
    Escribir "Numero 2: "
    Leer n2
    r <- 0
    Segun op Hacer
        '+': r <- n1 + n2
        '-': r <- n1 - n2
        '*': r <- n1 * n2
        '/':
            Si n2 <> 0 Entonces
                r <- trunc(n1 / n2)
            SiNo
                r <- 0
            FinSi
    FinSegun
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
