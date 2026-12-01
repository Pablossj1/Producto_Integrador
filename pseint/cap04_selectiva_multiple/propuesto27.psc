// Propuesto 27: Obtenga el nombre del estado civil según código: 0=Soltero, 1=Casado, 2=Divorciado, 3=Viudo.
Algoritmo Propuesto27
    Definir codigo Como Entero
    Definir estado Como Cadena
    Escribir "Codigo de estado civil (0-3): "
    Leer codigo
    Segun codigo Hacer
        0: estado <- "Soltero"
        1: estado <- "Casado"
        2: estado <- "Divorciado"
        3: estado <- "Viudo"
        De Otro Modo: estado <- "Codigo invalido"
    FinSegun
    Escribir "Estado civil: ", estado
FinAlgoritmo
