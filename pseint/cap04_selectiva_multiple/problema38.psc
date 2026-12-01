// Problema 38: Dado día, mes y año, determine si es una fecha correcta (considerar bisiestos).
Algoritmo Problema38
    Definir d, m, a, dmax Como Entero
    Definir r Como Cadena
    Escribir "Dia: "
    Leer d
    Escribir "Mes: "
    Leer m
    Escribir "Año: "
    Leer a
    dmax <- 0
    Segun m Hacer
        1, 3, 5, 7, 8, 10, 12:
            dmax <- 31
        4, 6, 9, 11:
            dmax <- 30
        2:
            Si a % 4 = 0 Y (a % 100 <> 0 O a % 400 = 0) Entonces
                dmax <- 29
            SiNo
                dmax <- 28
            FinSi
    FinSegun
    Si (d > 0 Y d <= dmax) Y (m > 0 Y m < 13) Y a > 0 Entonces
        r <- "CORRECTO"
    SiNo
        r <- "INCORRECTO"
    FinSi
    Escribir ""
    Escribir "Respuesta: ", r
FinAlgoritmo
