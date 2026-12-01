// Propuesto 74: Suma de dígitos pares e impares de un número usando un procedimiento
SubProceso SumarDigitos(numero, sumaPares Por Referencia, sumaImpares Por Referencia)
    Definir n, d Como Entero;
    n <- Abs(numero);
    sumaPares <- 0;
    sumaImpares <- 0;
    Mientras n > 0 Hacer
        d <- n MOD 10;
        Si d MOD 2 = 0 Entonces
            sumaPares <- sumaPares + d;
        SiNo
            sumaImpares <- sumaImpares + d;
        FinSi
        n <- Trunc(n / 10);
    FinMientras
FinSubProceso

Algoritmo Propuesto74
    Definir numero, sumaPares, sumaImpares Como Entero;
    Escribir "Ingrese un número entero:";
    Leer numero;
    SumarDigitos(numero, sumaPares, sumaImpares);
    Escribir "Suma de dígitos pares: ", sumaPares;
    Escribir "Suma de dígitos impares: ", sumaImpares;
FinAlgoritmo
