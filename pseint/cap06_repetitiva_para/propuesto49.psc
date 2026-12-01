// Propuesto 49: Obtenga la cantidad de los números primos de n cifras.
Algoritmo Propuesto49
    Definir n, inicio, fin, num, d, cantidad Como Entero
    Definir esPrimo Como Logico
    Escribir Sin Saltar "Cantidad de cifras (n): "
    Leer n
    cantidad <- 0
    Si n >= 1 Entonces
        inicio <- 10 ^ (n - 1)
        fin <- (10 ^ n) - 1
        Para num <- inicio Hasta fin Con Paso 1 Hacer
            Si num >= 2 Entonces
                esPrimo <- Verdadero
                d <- 2
                Mientras (d * d <= num) Y esPrimo Hacer
                    Si num MOD d = 0 Entonces
                        esPrimo <- Falso
                    FinSi
                    d <- d + 1
                FinMientras
                Si esPrimo Entonces
                    cantidad <- cantidad + 1
                FinSi
            FinSi
        FinPara
    FinSi
    Escribir ""
    Escribir "Cantidad de numeros primos de ", n, " cifras: ", cantidad
FinAlgoritmo
