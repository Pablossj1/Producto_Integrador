// Problema 30: Al ingresar el número de un mes, devolver la estación del año.
Algoritmo Problema30
    Definir m Como Entero
    Definir e Como Cadena
    Escribir "Mes: "
    Leer m
    Segun m Hacer
        1, 2, 3:
            e <- "VERANO"
        4, 5, 6:
            e <- "OTOÑO"
        7, 8, 9:
            e <- "INVIERNO"
        10, 11, 12:
            e <- "PRIMAVERA"
    FinSegun
    Escribir ""
    Escribir "Estacion: ", e
FinAlgoritmo
