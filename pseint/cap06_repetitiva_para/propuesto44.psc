// Propuesto 44: Calcule la suma y la cantidad de números de la serie de Fibonacci menores a N (empezando con 0 y 1).
Algoritmo Propuesto44
    Definir n, a, b, siguiente, suma, cantidad Como Entero
    Escribir Sin Saltar "Ingrese N: "
    Leer n
    a <- 0
    b <- 1
    suma <- 0
    cantidad <- 0
    Escribir ""
    Escribir Sin Saltar "Serie:"
    Mientras a < n Hacer
        Escribir Sin Saltar " ", a
        suma <- suma + a
        cantidad <- cantidad + 1
        siguiente <- a + b
        a <- b
        b <- siguiente
    FinMientras
    Escribir ""
    Escribir "Cantidad: ", cantidad
    Escribir "Suma: ", suma
FinAlgoritmo
