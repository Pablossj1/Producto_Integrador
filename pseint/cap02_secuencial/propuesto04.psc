// Propuesto 4: Calcular c y d mediante fórmulas algebraicas
Algoritmo Propuesto04
    Definir a, b, c, d, denom Como Real
    Escribir "Ingrese el valor de a: "
    Leer a
    Escribir "Ingrese el valor de b: "
    Leer b
    denom <- a ^ 2 - b ^ 2
    Si denom = 0 Entonces
        Escribir "Error: a^2 - b^2 no puede ser cero."
    SiNo
        c <- (4 * (a ^ 4) + 3 * b * a + b ^ 2) / denom
        d <- (3 * (c ^ 2) + a + b) / 4
        Escribir "c = ", c
        Escribir "d = ", d
    FinSi
FinAlgoritmo
