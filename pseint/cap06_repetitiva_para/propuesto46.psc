// Propuesto 46: Dada la cantidad de cifras y un divisor, determine cuántos números múltiplos existen del divisor con dichas cifras.
Algoritmo Propuesto46
    Definir cifras, divisor, inicio, fin, i, cantidad Como Entero
    Escribir Sin Saltar "Cantidad de cifras: "
    Leer cifras
    Escribir Sin Saltar "Divisor: "
    Leer divisor
    cantidad <- 0
    Si cifras >= 1 Y divisor <> 0 Entonces
        inicio <- 10 ^ (cifras - 1)
        fin <- (10 ^ cifras) - 1
        Para i <- inicio Hasta fin Con Paso 1 Hacer
            Si i MOD divisor = 0 Entonces
                cantidad <- cantidad + 1
            FinSi
        FinPara
    FinSi
    Escribir ""
    Escribir "Cantidad de multiplos de ", divisor, " con ", cifras, " cifras: ", cantidad
FinAlgoritmo
