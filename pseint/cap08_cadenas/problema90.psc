// Problema 90: Dado un carácter, determine si es una letra, número o símbolo.
Algoritmo Problema90
    // Variables
    Definir c, r Como Cadena
    // Entrada
    Escribir Sin Saltar "Caracter: "
    Leer c
    // Proceso
    c <- Mayusculas(c)
    Si c >= "0" Y c <= "9" Entonces
        r <- "ES NUMERO"
    SiNo
        Si c >= "A" Y c <= "Z" Entonces
            r <- "ES LETRA"
        SiNo
            r <- "ES SIMBOLO"
        FinSi
    FinSi
    // Salida
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
