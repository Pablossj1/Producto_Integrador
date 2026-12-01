// Problema 102: Ordene 4 números usando el método de ordenación por intercambio (burbuja). Cree un procedimiento para resolver el problema.
SubProceso Ordenar(n Por Referencia)
    Definir tmp, i, j, ls Como Entero
    ls <- 3
    Para i <- 0 Hasta ls - 1 Con Paso 1 Hacer
        Para j <- 0 Hasta ls - 1 Con Paso 1 Hacer
            Si n[j + 1] > n[j + 2] Entonces
                tmp <- n[j + 1]
                n[j + 1] <- n[j + 2]
                n[j + 2] <- tmp
            FinSi
        FinPara
    FinPara
FinSubProceso

Algoritmo Problema102
    // Variables
    Definir i Como Entero
    // Arreglos
    Dimension n[4]
    Definir n Como Entero
    // Entrada
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", (i + 1), ": "
        Leer n[i + 1]
    FinPara
    // Proceso
    Ordenar(n)
    // Salida
    Escribir ""
    Escribir "Ordenado"
    Para i <- 0 Hasta 3 Con Paso 1 Hacer
        Escribir "Numero ", (i + 1), ": ", n[i + 1]
    FinPara
FinAlgoritmo
