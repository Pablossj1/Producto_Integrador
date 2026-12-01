// Problema 37: Calificar lanzamiento de tres dados según cantidad de seis obtenidos.
Algoritmo Problema37
    Definir d1, d2, d3 Como Entero
    Definir p Como Cadena
    Escribir "Dado 1: "
    Leer d1
    Escribir "Dado 2: "
    Leer d2
    Escribir "Dado 3: "
    Leer d3
    Si d1 = 6 Y d2 = 6 Y d3 = 6 Entonces
        p <- "ORO"
    SiNoSi (d1 = 6 Y d2 = 6) O (d1 = 6 Y d3 = 6) O (d2 = 6 Y d3 = 6) Entonces
        p <- "PLATA"
    SiNoSi d1 = 6 O d2 = 6 O d3 = 6 Entonces
        p <- "BRONCE"
    SiNo
        p <- "PERDIO"
    FinSi
    Escribir ""
    Escribir "Premio: ", p
FinAlgoritmo
