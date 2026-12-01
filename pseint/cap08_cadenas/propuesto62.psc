// Propuesto 62: Invertir un nombre
Algoritmo Propuesto62
    Definir nombre, invertido Como Cadena;
    Definir i Como Entero;
    Escribir "Ingrese un nombre:";
    Leer nombre;
    invertido <- "";
    Para i <- Longitud(nombre) Hasta 1 Con Paso -1 Hacer
        invertido <- Concatenar(invertido, SubCadena(nombre, i, i));
    FinPara
    Escribir "Nombre invertido: ", invertido;
FinAlgoritmo
