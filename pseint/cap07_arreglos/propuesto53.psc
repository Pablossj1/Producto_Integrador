// Propuesto 53: Dados 6 números, almacénelos en un vector, luego obtenga cuántos números múltiplos de n ha ingresado.
Algoritmo Propuesto53
    Definir i, n, cantidad Como Entero
    Dimension v[6]
    Definir v Como Entero
    Para i <- 1 Hasta 6 Con Paso 1 Hacer
        Escribir Sin Saltar "Numero ", i, ": "
        Leer v[i]
    FinPara
    Escribir Sin Saltar "Ingrese el divisor (n): "
    Leer n
    cantidad <- 0
    Si n <> 0 Entonces
        Para i <- 1 Hasta 6 Con Paso 1 Hacer
            Si v[i] MOD n = 0 Entonces
                cantidad <- cantidad + 1
            FinSi
        FinPara
    FinSi
    Escribir ""
    Escribir "Cantidad de multiplos de ", n, ": ", cantidad
FinAlgoritmo
