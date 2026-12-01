// Propuesto 80: Multiplicación de dos matrices 2x2 usando una función
Funcion valor <- MultiplicarCelda(a, b, i, j)
    Definir valor Como Real;
    valor <- a[i, 1] * b[1, j] + a[i, 2] * b[2, j];
FinFuncion

Algoritmo Propuesto80
    Definir a, b, c Como Real;
    Definir i, j Como Entero;
    Dimension a[2, 2], b[2, 2], c[2, 2];

    Escribir "Ingrese los elementos de la matriz A (2x2):";
    Para i <- 1 Hasta 2 Hacer
        Para j <- 1 Hasta 2 Hacer
            Escribir "A[", i, ",", j, "]:";
            Leer a[i, j];
        FinPara
    FinPara

    Escribir "Ingrese los elementos de la matriz B (2x2):";
    Para i <- 1 Hasta 2 Hacer
        Para j <- 1 Hasta 2 Hacer
            Escribir "B[", i, ",", j, "]:";
            Leer b[i, j];
        FinPara
    FinPara

    Para i <- 1 Hasta 2 Hacer
        Para j <- 1 Hasta 2 Hacer
            c[i, j] <- MultiplicarCelda(a, b, i, j);
        FinPara
    FinPara

    Escribir "Matriz resultante C = A * B:";
    Para i <- 1 Hasta 2 Hacer
        Escribir c[i, 1], "  ", c[i, 2];
    FinPara
FinAlgoritmo
