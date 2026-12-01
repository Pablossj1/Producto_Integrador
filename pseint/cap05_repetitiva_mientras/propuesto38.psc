// Propuesto 38: Dado un rango de números (a y b), determine cuántos números capicúa hay.
Algoritmo Propuesto38
    Definir a, b, aux, num, temp, inv, cantidad Como Entero
    Escribir "Inicio del rango (a): "
    Leer a
    Escribir "Fin del rango (b): "
    Leer b
    Si a > b Entonces
        aux <- a
        a <- b
        b <- aux
    FinSi
    cantidad <- 0
    num <- a
    Mientras num <= b Hacer
        Si num >= 0 Entonces
            temp <- num
            inv <- 0
            Mientras temp > 0 Hacer
                inv <- inv * 10 + (temp MOD 10)
                temp <- Trunc(temp / 10)
            FinMientras
            Si inv = num Entonces
                cantidad <- cantidad + 1
            FinSi
        FinSi
        num <- num + 1
    FinMientras
    Escribir "Cantidad de numeros capicua: ", cantidad
FinAlgoritmo
