// Propuesto 45: Dado un rango de números (a y b), determine cuántos números capicúa hay (usando Para).
Algoritmo Propuesto45
    Definir a, b, aux, i, temp, inv, cantidad Como Entero
    Escribir Sin Saltar "Ingrese inicio del rango (a): "
    Leer a
    Escribir Sin Saltar "Ingrese fin del rango (b): "
    Leer b
    Si a > b Entonces
        aux <- a
        a <- b
        b <- aux
    FinSi
    cantidad <- 0
    Para i <- a Hasta b Con Paso 1 Hacer
        Si i >= 0 Entonces
            temp <- i
            inv <- 0
            Mientras temp > 0 Hacer
                inv <- inv * 10 + (temp MOD 10)
                temp <- trunc(temp / 10)
            FinMientras
            Si inv = i Entonces
                cantidad <- cantidad + 1
            FinSi
        FinSi
    FinPara
    Escribir ""
    Escribir "Cantidad de numeros capicua: ", cantidad
FinAlgoritmo
