// Propuesto 34: Dado un número entero, determinar cuántos dígitos 0 contiene.
Algoritmo Propuesto34
    Definir n, temp, ceros Como Entero
    Escribir "Numero entero: "
    Leer n
    temp <- Abs(n)
    ceros <- 0
    Si temp = 0 Entonces
        ceros <- 1
    SiNo
        Mientras temp > 0 Hacer
            Si temp MOD 10 = 0 Entonces
                ceros <- ceros + 1
            FinSi
            temp <- Trunc(temp / 10)
        FinMientras
    FinSi
    Escribir "Cantidad de digitos 0: ", ceros
FinAlgoritmo
