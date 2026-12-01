// Propuesto 72: Promedio de las dos notas mayores usando un procedimiento
SubProceso Promedio(n1, n2, n3, prom Por Referencia)
    Definir menor Como Real;
    menor <- n1;
    Si n2 < menor Entonces
        menor <- n2;
    FinSi
    Si n3 < menor Entonces
        menor <- n3;
    FinSi
    prom <- (n1 + n2 + n3 - menor) / 2;
FinSubProceso

Algoritmo Propuesto72
    Definir n1, n2, n3, prom Como Real;
    Escribir "Ingrese la nota 1:";
    Leer n1;
    Escribir "Ingrese la nota 2:";
    Leer n2;
    Escribir "Ingrese la nota 3:";
    Leer n3;
    Promedio(n1, n2, n3, prom);
    Escribir "Promedio de las dos notas mayores: ", prom;
FinAlgoritmo
