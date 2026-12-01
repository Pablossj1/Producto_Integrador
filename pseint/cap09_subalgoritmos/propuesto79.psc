// Propuesto 79: Determinar si una palabra es palíndromo usando una función
Funcion res <- EsPalindromo(palabra)
    Definir res Como Logico;
    Definir limpia, invertida Como Cadena;
    Definir i Como Entero;
    limpia <- Minusculas(palabra);
    invertida <- "";
    Para i <- Longitud(limpia) Hasta 1 Con Paso -1 Hacer
        invertida <- Concatenar(invertida, SubCadena(limpia, i, i));
    FinPara
    res <- (Longitud(limpia) > 0 Y limpia = invertida);
FinFuncion

Algoritmo Propuesto79
    Definir palabra Como Cadena;
    Escribir "Ingrese una palabra:";
    Leer palabra;
    Si EsPalindromo(palabra) Entonces
        Escribir "La palabra ", palabra, " ES palíndromo.";
    SiNo
        Escribir "La palabra ", palabra, " NO es palíndromo.";
    FinSi
FinAlgoritmo
