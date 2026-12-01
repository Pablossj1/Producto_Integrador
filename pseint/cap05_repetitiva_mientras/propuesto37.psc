// Propuesto 37: Dado un rango de números (a y b), determine cuántos números primos contiene.
Algoritmo Propuesto37
    Definir a, b, temp, num, d, cantidad Como Entero
    Definir es_primo Como Logico
    Escribir "Inicio del rango (a): "
    Leer a
    Escribir "Fin del rango (b): "
    Leer b
    Si a > b Entonces
        temp <- a
        a <- b
        b <- temp
    FinSi
    cantidad <- 0
    num <- a
    Mientras num <= b Hacer
        Si num >= 2 Entonces
            es_primo <- Verdadero
            d <- 2
            Mientras d * d <= num Y es_primo Hacer
                Si num MOD d = 0 Entonces
                    es_primo <- Falso
                FinSi
                d <- d + 1
            FinMientras
            Si es_primo Entonces
                cantidad <- cantidad + 1
            FinSi
        FinSi
        num <- num + 1
    FinMientras
    Escribir "Cantidad de numeros primos: ", cantidad
FinAlgoritmo
