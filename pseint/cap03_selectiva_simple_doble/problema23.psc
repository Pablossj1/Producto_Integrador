// Problema 23: Elabore un algoritmo que resuelva una ecuación de primer grado: ax + b = 0.
Algoritmo Problema23
    Definir a, b, x Como Real
    Escribir "a: "
    Leer a
    Escribir "b: "
    Leer b
    Si a <> 0 Entonces
        x <- -b / a
    SiNo
        x <- 0
    FinSi
    Escribir ""
    Escribir "x: ", x
FinAlgoritmo
