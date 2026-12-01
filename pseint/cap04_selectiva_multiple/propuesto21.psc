// Propuesto 21: Dado el número de un mes (1-12), devolver el mes en letras.
Algoritmo Propuesto21
    Definir mes Como Entero
    Definir nombre Como Cadena
    Escribir "Numero de mes (1-12): "
    Leer mes
    Segun mes Hacer
        1: nombre <- "Enero"
        2: nombre <- "Febrero"
        3: nombre <- "Marzo"
        4: nombre <- "Abril"
        5: nombre <- "Mayo"
        6: nombre <- "Junio"
        7: nombre <- "Julio"
        8: nombre <- "Agosto"
        9: nombre <- "Septiembre"
        10: nombre <- "Octubre"
        11: nombre <- "Noviembre"
        12: nombre <- "Diciembre"
        De Otro Modo: nombre <- "Mes invalido"
    FinSegun
    Escribir "Mes: ", nombre
FinAlgoritmo
