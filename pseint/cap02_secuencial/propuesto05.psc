// Propuesto 5: Porcentaje de cuatro números enteros respecto a su suma
Algoritmo Propuesto05
    Definir n1, n2, n3, n4, suma Como Entero
    Definir p1, p2, p3, p4 Como Real
    Escribir "Ingrese el primer número entero: "
    Leer n1
    Escribir "Ingrese el segundo número entero: "
    Leer n2
    Escribir "Ingrese el tercer número entero: "
    Leer n3
    Escribir "Ingrese el cuarto número entero: "
    Leer n4
    suma <- n1 + n2 + n3 + n4
    Si suma = 0 Entonces
        Escribir "Error: La suma de los 4 números es 0."
    SiNo
        p1 <- (n1 * 100) / suma
        p2 <- (n2 * 100) / suma
        p3 <- (n3 * 100) / suma
        p4 <- (n4 * 100) / suma
        Escribir "Suma total: ", suma
        Escribir "Porcentaje 1: ", p1, "%"
        Escribir "Porcentaje 2: ", p2, "%"
        Escribir "Porcentaje 3: ", p3, "%"
        Escribir "Porcentaje 4: ", p4, "%"
    FinSi
FinAlgoritmo
