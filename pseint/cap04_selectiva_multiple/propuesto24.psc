// Propuesto 24: Dado el número de un canal de televisión, determine cuál es el nombre del canal.
Algoritmo Propuesto24
    Definir canal Como Entero
    Definir nombre Como Cadena
    Escribir "Numero de canal (2, 4, 5, 7, 9, 13): "
    Leer canal
    Segun canal Hacer
        2: nombre <- "Latina"
        4: nombre <- "America TV"
        5: nombre <- "Panamericana"
        7: nombre <- "TV Peru"
        9: nombre <- "ATV"
        13: nombre <- "Global TV"
        De Otro Modo: nombre <- "Canal desconocido"
    FinSegun
    Escribir "Canal: ", nombre
FinAlgoritmo
