// Problema 89: Al ingresar una letra determine si es una vocal.
Algoritmo Problema89
    // Variables
    Definir l, r Como Cadena
    // Entrada
    Escribir Sin Saltar "Letra: "
    Leer l
    // Proceso
    l <- Mayusculas(l)
    Si l = "A" O l = "E" O l = "I" O l = "O" O l = "U" Entonces
        r <- "ES VOCAL"
    SiNo
        r <- "NO ES VOCAL"
    FinSi
    // Salida
    Escribir ""
    Escribir "Respuesta: ", r
FinAlgoritmo
