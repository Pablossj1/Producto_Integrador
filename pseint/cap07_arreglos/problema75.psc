// Problema 75: Busque un número en 7 números ingresados; determine la posición y si existe o no el número buscado. Use el método de búsqueda secuencial.
Algoritmo Problema75
    // Variables
    Definir nb, p, i Como Entero
    Definir r Como Cadena
    // Arreglos
    Dimension n[7]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 6 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer n[i + 1]
    FinPara
    Escribir Sin Saltar "Numero a buscar: "
    Leer nb
    // Proceso
    r <- "NO EXISTE"
    p <- -1
    Para i <- 0 Hasta 6 Con Paso 1 Hacer
        Si n[i + 1] == nb Entonces
            r <- "EXISTE"
            p <- i
            i <- 6
        FinSi
    FinPara
    // Salida
    Escribir ""
    Escribir "Respuesta: ", r
    Escribir "Posicion: ", p
FinAlgoritmo
