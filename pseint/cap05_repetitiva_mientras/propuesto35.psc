// Propuesto 35: Se requiere saber si existe un determinado dígito en un número dado.
Algoritmo Propuesto35
    Definir n, d, temp Como Entero
    Definir existe Como Logico
    Escribir "Numero entero: "
    Leer n
    Escribir "Digito a buscar (0-9): "
    Leer d
    temp <- Abs(n)
    existe <- Falso
    Si temp = 0 Entonces
        existe <- (d = 0)
    SiNo
        Mientras temp > 0 Y NO existe Hacer
            Si temp MOD 10 = d Entonces
                existe <- Verdadero
            FinSi
            temp <- Trunc(temp / 10)
        FinMientras
    FinSi
    Si existe Entonces
        Escribir "El digito ", d, " SI existe en el numero ", n
    SiNo
        Escribir "El digito ", d, " NO existe en el numero ", n
    FinSi
FinAlgoritmo
