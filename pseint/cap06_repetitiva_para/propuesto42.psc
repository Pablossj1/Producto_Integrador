// Propuesto 42: Obtener la suma y la cantidad de los números divisibles por 3 y 5 a la vez, de los N primeros números naturales.
Algoritmo Propuesto42
    Definir n, i, suma, cantidad Como Entero
    Escribir Sin Saltar "Ingrese N: "
    Leer n
    suma <- 0
    cantidad <- 0
    Para i <- 1 Hasta n Con Paso 1 Hacer
        Si (i MOD 3 = 0) Y (i MOD 5 = 0) Entonces
            suma <- suma + i
            cantidad <- cantidad + 1
        FinSi
    FinPara
    Escribir ""
    Escribir "Cantidad de divisibles por 3 y 5: ", cantidad
    Escribir "Suma de divisibles por 3 y 5: ", suma
FinAlgoritmo
