// Problema 12: Determinar si un número entero es positivo, negativo o neutro.
Algoritmo Problema12
    Definir n Como Entero
    Definir r Como Cadena
    Escribir "Numero: "
    Leer n
    Si n > 0 Entonces
        r <- "POSITIVO"
    SiNo
        Si n < 0 Entonces
            r <- "NEGATIVO"
        SiNo
            r <- "NEUTRO"
        FinSi
    FinSi
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
