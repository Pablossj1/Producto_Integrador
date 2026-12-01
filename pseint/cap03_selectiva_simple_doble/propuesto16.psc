// Propuesto 16: Promedio de las tres mejores notas de cuatro y condición de aprobación
Algoritmo Propuesto16
    Definir n1, n2, n3, n4, menor, promedio Como Real
    Escribir "Ingrese la nota 1: "
    Leer n1
    Escribir "Ingrese la nota 2: "
    Leer n2
    Escribir "Ingrese la nota 3: "
    Leer n3
    Escribir "Ingrese la nota 4: "
    Leer n4
    menor <- n1
    Si n2 < menor Entonces
        menor <- n2
    FinSi
    Si n3 < menor Entonces
        menor <- n3
    FinSi
    Si n4 < menor Entonces
        menor <- n4
    FinSi
    promedio <- (n1 + n2 + n3 + n4 - menor) / 3
    Escribir "Promedio de las 3 mejores notas: ", promedio
    Si promedio >= 11 Entonces
        Escribir "Aprobado"
    SiNo
        Escribir "Desaprobado"
    FinSi
FinAlgoritmo
