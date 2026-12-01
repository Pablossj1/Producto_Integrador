// Problema 62: Indicar si un número es perfecto o no (Para).
Algoritmo Problema62
    Definir n, s, i Como Entero
    Definir r Como Cadena
    Escribir "Numero: "
    Leer n
    s <- 0
    Para i <- 1 Hasta trunc(n / 2) Con Paso 1 Hacer
        Si n % i = 0 Entonces
            s <- s + i
        FinSi
    FinPara
    Si n = s Entonces
        r <- "PERFECTO"
    SiNo
        r <- "NO ES PERFECTO"
    FinSi
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
