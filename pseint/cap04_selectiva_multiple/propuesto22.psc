// Propuesto 22: Lea un número del 1 al 7 y devuelva el día de la semana, considere que 1 es Domingo.
Algoritmo Propuesto22
    Definir dia Como Entero
    Definir nombre Como Cadena
    Escribir "Numero de dia (1-7): "
    Leer dia
    Segun dia Hacer
        1: nombre <- "Domingo"
        2: nombre <- "Lunes"
        3: nombre <- "Martes"
        4: nombre <- "Miercoles"
        5: nombre <- "Jueves"
        6: nombre <- "Viernes"
        7: nombre <- "Sabado"
        De Otro Modo: nombre <- "Dia invalido"
    FinSegun
    Escribir "Dia: ", nombre
FinAlgoritmo
