// Problema 65: Dado un rango numérico entero, obtener cantidad de positivos y negativos que existen en el rango.
Algoritmo Problema65
    Definir ni, nf, cp, cn, i Como Entero
    Escribir "Num. Inicial: "
    Leer ni
    Escribir "Num. Final: "
    Leer nf
    cp <- 0
    cn <- 0
    Para i <- ni Hasta nf Con Paso 1 Hacer
        Si i <> 0 Entonces
            Si i < 0 Entonces
                cn <- cn + 1
            SiNo
                cp <- cp + 1
            FinSi
        FinSi
    FinPara
    Escribir ""
    Escribir "Cant. Positivo: ", cp
    Escribir "Cant. Negativo: ", cn
FinAlgoritmo
