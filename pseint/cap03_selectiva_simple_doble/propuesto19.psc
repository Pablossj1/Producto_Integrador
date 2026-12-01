// Propuesto 19: Determinar si tres longitudes forman un triángulo
Algoritmo Propuesto19
    Definir a, b, c Como Real
    Escribir "Ingrese la longitud del lado a: "
    Leer a
    Escribir "Ingrese la longitud del lado b: "
    Leer b
    Escribir "Ingrese la longitud del lado c: "
    Leer c
    Si a > 0 Y b > 0 Y c > 0 Y a > Abs(b - c) Y a < b + c Y b > Abs(a - c) Y b < a + c Y c > Abs(a - b) Y c < a + b Entonces
        Escribir "Las longitudes forman un triángulo."
    SiNo
        Escribir "Las longitudes NO forman un triángulo."
    FinSi
FinAlgoritmo
