// Propuesto 20: Tipo de triángulo según sus lados
Algoritmo Propuesto20
    Definir a, b, c Como Real
    Escribir "Ingrese la longitud del lado a: "
    Leer a
    Escribir "Ingrese la longitud del lado b: "
    Leer b
    Escribir "Ingrese la longitud del lado c: "
    Leer c
    Si NO (a > 0 Y b > 0 Y c > 0 Y a > Abs(b - c) Y a < b + c Y b > Abs(a - c) Y b < a + c Y c > Abs(a - b) Y c < a + b) Entonces
        Escribir "Las longitudes NO forman un triángulo."
    SiNo
        Si a = b Y b = c Entonces
            Escribir "Triángulo Equilátero"
        SiNo
            Si a = b O a = c O b = c Entonces
                Escribir "Triángulo Isósceles"
            SiNo
                Escribir "Triángulo Escaleno"
            FinSi
        FinSi
    FinSi
FinAlgoritmo
