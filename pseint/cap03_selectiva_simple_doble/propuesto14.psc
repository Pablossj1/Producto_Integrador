// Propuesto 14: Doble si es positivo, triple si es negativo y cero si es neutro
Algoritmo Propuesto14
    Definir n, resultado Como Entero
    Escribir "Ingrese un número entero: "
    Leer n
    Si n > 0 Entonces
        resultado <- n * 2
    SiNo
        Si n < 0 Entonces
            resultado <- n * 3
        SiNo
            resultado <- 0
        FinSi
    FinSi
    Escribir "Resultado: ", resultado
FinAlgoritmo
