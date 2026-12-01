// Problema 36: Precio a pagar según producto (1..3) y calidad (1..3).
Algoritmo Problema36
    Definir c, p, precio Como Entero
    Escribir "Calidad: "
    Leer c
    Escribir "Producto: "
    Leer p
    precio <- 0
    Segun c Hacer
        1:
            Segun p Hacer
                1: precio <- 5000
                2: precio <- 4500
                3: precio <- 4000
            FinSegun
        2:
            Segun p Hacer
                1: precio <- 4500
                2: precio <- 4000
                3: precio <- 3500
            FinSegun
        3:
            Segun p Hacer
                1: precio <- 4000
                2: precio <- 3500
                3: precio <- 3000
            FinSegun
    FinSegun
    Escribir ""
    Escribir "Precio: ", precio
FinAlgoritmo
