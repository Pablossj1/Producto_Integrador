// Problema 34: Importe de examen de admisión según colegio (N/P) y nivel (A/B/C).
Algoritmo Problema34
    Definir c, n Como Caracter
    Definir mp Como Entero
    Escribir "Colegio: "
    Leer c
    Escribir "Nivel: "
    Leer n
    mp <- 0
    Si Mayusculas(c) = "N" Entonces
        Segun Mayusculas(n) Hacer
            "A": mp <- 300
            "B": mp <- 200
            "C": mp <- 100
        FinSegun
    SiNo
        Si Mayusculas(c) = "P" Entonces
            Segun Mayusculas(n) Hacer
                "A": mp <- 400
                "B": mp <- 300
                "C": mp <- 200
            FinSegun
        FinSi
    FinSi
    Escribir ""
    Escribir "Monto a pagar: ", mp
FinAlgoritmo
