// Problema 63: Dados 2 números, diga si son amigos o no (Para).
Algoritmo Problema63
    Definir i, n1, n2, s1, s2 Como Entero
    Definir r Como Cadena
    Escribir "Numero 1: "
    Leer n1
    Escribir "Numero 2: "
    Leer n2
    s1 <- 0
    Para i <- 1 Hasta trunc(n1 / 2) Con Paso 1 Hacer
        Si n1 % i = 0 Entonces
            s1 <- s1 + i
        FinSi
    FinPara
    s2 <- 0
    Para i <- 1 Hasta trunc(n2 / 2) Con Paso 1 Hacer
        Si n2 % i = 0 Entonces
            s2 <- s2 + i
        FinSi
    FinPara
    Si n1 = s2 Y n2 = s1 Entonces
        r <- "SON AMIGOS"
    SiNo
        r <- "NO SON AMIGOS"
    FinSi
    Escribir ""
    Escribir "Resultado: ", r
FinAlgoritmo
