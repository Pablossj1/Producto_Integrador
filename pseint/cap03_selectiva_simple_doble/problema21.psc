// Problema 21: Al ingresar el valor de una temperatura, obtener el tipo de clima.
Algoritmo Problema21
    Definir t Como Entero
    Definir c Como Cadena
    Escribir "Temperatura: "
    Leer t
    Si t < 10 Entonces
        c <- "FRIO"
    SiNo
        Si t <= 20 Entonces
            c <- "NUBLADO"
        SiNo
            Si t <= 30 Entonces
                c <- "CALOR"
            SiNo
                c <- "TROPICAL"
            FinSi
        FinSi
    FinSi
    Escribir ""
    Escribir "Clima: ", c
FinAlgoritmo
