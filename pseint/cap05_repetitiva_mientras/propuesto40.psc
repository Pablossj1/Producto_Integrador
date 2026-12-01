// Propuesto 40: Dados 2 números, obtener el MCD (máximo común divisor) usando el método de factorización simultánea.
Algoritmo Propuesto40
    Definir a, b, x, y, d, mcd Como Entero
    Escribir "Primer numero: "
    Leer a
    Escribir "Segundo numero: "
    Leer b
    x <- Abs(a)
    y <- Abs(b)
    Si x = 0 Entonces
        mcd <- y
    SiNo
        Si y = 0 Entonces
            mcd <- x
        SiNo
            mcd <- 1
            d <- 2
            Mientras d <= x Y d <= y Hacer
                Si x MOD d = 0 Y y MOD d = 0 Entonces
                    mcd <- mcd * d
                    x <- Trunc(x / d)
                    y <- Trunc(y / d)
                SiNo
                    d <- d + 1
                FinSi
            FinMientras
        FinSi
    FinSi
    Escribir "MCD (Factorizacion simultanea): ", mcd
FinAlgoritmo
