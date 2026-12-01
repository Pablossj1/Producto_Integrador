// Propuesto 76: Área de un rectángulo usando una función
Funcion area <- AreaRectangulo(base, altura)
    Definir area Como Real;
    area <- base * altura;
FinFuncion

Algoritmo Propuesto76
    Definir base, altura, area Como Real;
    Escribir "Ingrese la base del rectángulo:";
    Leer base;
    Escribir "Ingrese la altura del rectángulo:";
    Leer altura;
    area <- AreaRectangulo(base, altura);
    Escribir "Área del rectángulo: ", area;
FinAlgoritmo
