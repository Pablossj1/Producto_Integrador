// Problema 60: Obtener la suma de pares e impares de los primeros N números enteros positivos (Para).
Algoritmo Problema60
    Definir i, sp, si, n Como Entero
    Escribir "Numero: "
    Leer n
    si <- 0
    Para i <- 1 Hasta n Con Paso 2 Hacer
        si <- si + i
    FinPara
    sp <- 0
    Para i <- 2 Hasta n Con Paso 2 Hacer
        sp <- sp + i
    FinPara
    Escribir ""
    Escribir "Suma pares: ", sp
    Escribir "Suma impares: ", si
FinAlgoritmo
