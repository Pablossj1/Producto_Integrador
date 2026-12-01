// Problema 33: Determinar facultad según puntaje de ingreso.
Algoritmo Problema33
    Definir p Como Entero
    Definir f Como Cadena
    Escribir "Puntaje: "
    Leer p
    Si p >= 70 Y p <= 79 Entonces
        f <- "CIENCIAS"
    SiNoSi p >= 80 Y p <= 89 Entonces
        f <- "INDUSTRIAL"
    SiNoSi p >= 90 Y p <= 99 Entonces
        f <- "ELECTRONICA"
    SiNoSi p >= 100 Entonces
        f <- "SISTEMAS"
    SiNo
        f <- "NINGUNA"
    FinSi
    Escribir ""
    Escribir "Facultad: ", f
FinAlgoritmo
