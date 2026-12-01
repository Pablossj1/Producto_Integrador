// Problema 35: Dado el número de mes y año, determinar nombre de mes y cantidad de días.
Algoritmo Problema35
    Definir m, a, d Como Entero
    Definir ml Como Cadena
    Escribir "Mes: "
    Leer m
    Escribir "Año: "
    Leer a
    d <- 0
    ml <- ""
    Segun m Hacer
        1: d <- 31; ml <- "ENERO"
        2:
            Si a % 4 = 0 Y (a % 100 <> 0 O a % 400 = 0) Entonces
                d <- 29
            SiNo
                d <- 28
            FinSi
            ml <- "FEBRERO"
        3: d <- 31; ml <- "MARZO"
        4: d <- 30; ml <- "ABRIL"
        5: d <- 31; ml <- "MAYO"
        6: d <- 30; ml <- "JUNIO"
        7: d <- 31; ml <- "JULIO"
        8: d <- 31; ml <- "AGOSTO"
        9: d <- 30; ml <- "SEPTIEMBRE"
        10: d <- 31; ml <- "OCTUBRE"
        11: d <- 30; ml <- "NOVIEMBRE"
        12: d <- 31; ml <- "DICIEMBRE"
    FinSegun
    Escribir ""
    Escribir "Mes: ", ml
    Escribir "Dias: ", d
FinAlgoritmo
