// Problema 93: Determine cuántas veces se repite una letra en una frase dada.
Algoritmo Problema93
    // Variables
    Definir f, l Como Cadena
    Definir c, i Como Entero
    // Entrada
    Escribir Sin Saltar "Frase: "
    Leer f
    Escribir Sin Saltar "Letra: "
    Leer l
    // Proceso
    c <- 0
    Para i <- 1 Hasta Longitud(f) Con Paso 1 Hacer
        Si Mayusculas(SubCadena(f, i, i)) = Mayusculas(SubCadena(l, 1, 1)) Entonces
            c <- c + 1
        FinSi
    FinPara
    // Salida
    Escribir ""
    Escribir "Cantidad: ", c
FinAlgoritmo
