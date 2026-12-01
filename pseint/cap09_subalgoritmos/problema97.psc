// Problema 97: Dados dos números enteros diferentes, devolver el número mayor. Cree una función para resolver el problema.
Funcion m <- Mayor(n1, n2)
    Definir m Como Entero
    m <- 0
    Si n1 > n2 Entonces
        m <- n1
    FinSi
    Si n2 > n1 Entonces
        m <- n2
    FinSi
FinFuncion

Algoritmo Problema97
    // Variables
    Definir n1, n2, m Como Entero
    // Entrada
    Escribir Sin Saltar "Numero 1: "
    Leer n1
    Escribir Sin Saltar "Numero 2: "
    Leer n2
    // Proceso
    m <- Mayor(n1, n2)
    // Salida
    Escribir ""
    Escribir "Mayor: ", m
FinAlgoritmo
