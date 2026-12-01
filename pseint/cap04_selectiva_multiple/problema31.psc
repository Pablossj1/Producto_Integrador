// Problema 31: Dada la nota promedio de un alumno, obtener la categoría.
Algoritmo Problema31
    Definir p Como Entero
    Definir c Como Cadena
    Escribir "Promedio: "
    Leer p
    Si p >= 0 Y p <= 5 Entonces
        c <- "PESIMO"
    SiNoSi p >= 6 Y p <= 10 Entonces
        c <- "MALO"
    SiNoSi p >= 11 Y p <= 14 Entonces
        c <- "REGULAR"
    SiNoSi p >= 15 Y p <= 17 Entonces
        c <- "BUENO"
    SiNoSi p >= 18 Y p <= 20 Entonces
        c <- "EXCELENTE"
    FinSi
    Escribir ""
    Escribir "Categoria: ", c
FinAlgoritmo
