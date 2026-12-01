// Propuesto 78: Invertir un número entero usando una función
Funcion invertido <- InvertirNumero(numero)
    Definir invertido, signo, n Como Entero;
    Si numero < 0 Entonces
        signo <- -1;
    SiNo
        signo <- 1;
    FinSi
    n <- Abs(numero);
    invertido <- 0;
    Mientras n > 0 Hacer
        invertido <- invertido * 10 + (n MOD 10);
        n <- Trunc(n / 10);
    FinMientras
    invertido <- signo * invertido;
FinFuncion

Algoritmo Propuesto78
    Definir numero Como Entero;
    Escribir "Ingrese un número entero:";
    Leer numero;
    Escribir "Número invertido: ", InvertirNumero(numero);
FinAlgoritmo
