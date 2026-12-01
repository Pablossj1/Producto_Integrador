// Propuesto 66: Determinar si una palabra es palíndromo
Algoritmo Propuesto66
    Definir palabra, limpia, invertida Como Cadena;
    Definir i Como Entero;
    Escribir "Ingrese una palabra:";
    Leer palabra;
    limpia <- Minusculas(palabra);
    invertida <- "";
    Para i <- Longitud(limpia) Hasta 1 Con Paso -1 Hacer
        invertida <- Concatenar(invertida, SubCadena(limpia, i, i));
    FinPara

    Si Longitud(limpia) > 0 Y limpia = invertida Entonces
        Escribir "La palabra ", palabra, " ES palíndromo.";
    SiNo
        Escribir "La palabra ", palabra, " NO es palíndromo.";
    FinSi
FinAlgoritmo
