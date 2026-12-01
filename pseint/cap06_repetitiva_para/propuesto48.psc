// Propuesto 48: Calcule de cuántas formas se pueden ordenar n objetos (permutaciones = n!).
Algoritmo Propuesto48
    Definir n, i, perm Como Entero
    Escribir Sin Saltar "Cantidad de objetos (n): "
    Leer n
    perm <- 1
    Para i <- 1 Hasta n Con Paso 1 Hacer
        perm <- perm * i
    FinPara
    Escribir ""
    Escribir "Formas de ordenar ", n, " objetos (", n, "!): ", perm
FinAlgoritmo
