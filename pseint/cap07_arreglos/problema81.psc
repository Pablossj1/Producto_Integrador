// Problema 81: Busque un número dentro de una matriz de 4x3, determine la posición y si existe o no el número buscado, use el método de búsqueda secuencial.
Algoritmo Problema81
    // Variables
    Definir nb, i, j, p1, p2 Como Entero
    Definir r Como Cadena
    // Arreglos
    Dimension n[4, 3]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        Para j <- 0 Hasta 2 Con Paso 1 Hacer
            Escribir Sin Saltar "Numero (", i, ",", j, "): "
            Leer n[i + 1, j + 1]
        FinPara
    FinPara
    Escribir Sin Saltar "Numero a buscar: "
    Leer nb
    // Proceso
    r <- "NO EXISTE"
    p1 <- -1
    p2 <- -1
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        Para j <- 0 Hasta 2 Con Paso 1 Hacer
            Si n[i + 1, j + 1] == nb Entonces
                r <- "SI EXISTE"
                p1 <- i
                p2 <- j
                j <- 2
                i <- 3
            FinSi
        FinPara
    FinPara
    // Salida
    Escribir ""
    Escribir "Respuesta: ", r
    Escribir "Posicion 1era Dim.: ", p1
    Escribir "Posicion 2da Dim.: ", p2
FinAlgoritmo
