// Problema 98: Determinar si un número entero es par o impar. Cree un procedimiento para resolver el problema.
SubProceso ParImpar(num, res Por Referencia)
    Si num % 2 == 0 Entonces
        res <- "PAR"
    SiNo
        res <- "IMPAR"
    FinSi
FinSubProceso

Algoritmo Problema98
    // Variables
    Definir n Como Entero
    Definir r Como Cadena
    // Entrada
    Escribir Sin Saltar "Numero: "
    Leer n
    // Proceso
    ParImpar(n, r)
    // Salida
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
