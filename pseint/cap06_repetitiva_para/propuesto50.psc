// Propuesto 50: Obtenga la cantidad de los números capicúas de n cifras.
Algoritmo Propuesto50
    Definir n, inicio, fin, num, temp, inv, cantidad Como Entero
    Escribir Sin Saltar "Cantidad de cifras (n): "
    Leer n
    cantidad <- 0
    Si n >= 1 Entonces
        inicio <- 10 ^ (n - 1)
        fin <- (10 ^ n) - 1
        Para num <- inicio Hasta fin Con Paso 1 Hacer
            temp <- num
            inv <- 0
            Mientras temp > 0 Hacer
                inv <- inv * 10 + (temp MOD 10)
                temp <- trunc(temp / 10)
            FinMientras
            Si inv = num Entonces
                cantidad <- cantidad + 1
            FinSi
        FinPara
    FinSi
    Escribir ""
    Escribir "Cantidad de numeros capicuas de ", n, " cifras: ", cantidad
FinAlgoritmo
