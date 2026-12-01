// Problema 68: Determine si un número es primo (Para).
Algoritmo Problema68
    Definir n, i Como Entero
    Definir flag Como Logico
    Definir r Como Cadena
    Escribir "Numero: "
    Leer n
    flag <- Verdadero
    Para i <- 2 Hasta trunc(n / 2) Con Paso 1 Hacer
        Si n % i = 0 Entonces
            flag <- Falso
            i <- n
        FinSi
    FinPara
    Si flag Y n > 1 Entonces
        r <- "ES PRIMO"
    SiNo
        r <- "NO ES PRIMO"
    FinSi
    Escribir ""
    Escribir "Respuesta: ", r
FinAlgoritmo
