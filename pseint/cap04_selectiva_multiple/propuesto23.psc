// Propuesto 23: Dados los operadores aritméticos (+, -, * y /), devuelva el nombre del operador (Suma, Resta, Multiplicación, División).
Algoritmo Propuesto23
    Definir op, nombre Como Cadena
    Escribir "Operador (+, -, *, /): "
    Leer op
    Segun op Hacer
        "+": nombre <- "Suma"
        "-": nombre <- "Resta"
        "*": nombre <- "Multiplicacion"
        "/": nombre <- "Division"
        De Otro Modo: nombre <- "Operador invalido"
    FinSegun
    Escribir "Nombre del operador: ", nombre
FinAlgoritmo
