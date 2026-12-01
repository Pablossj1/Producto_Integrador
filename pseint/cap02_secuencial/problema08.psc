// Problema 8: Calcular el interés compuesto generado por un capital depositado.
Algoritmo Problema08
    Definir c, r, t, i, m Como Real
    Escribir "Capital: "
    Leer c
    Escribir "Tasa de interes: "
    Leer r
    Escribir "Tiempo: "
    Leer t
    m <- ((1.0 + r / 100.0) ^ t) * c
    i <- m - c
    Escribir ""
    Escribir "Interes: ", i
    Escribir "Monto: ", m
FinAlgoritmo
