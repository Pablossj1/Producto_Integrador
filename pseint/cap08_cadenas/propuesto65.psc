// Propuesto 65: Determinar si una palabra existe en una frase
Algoritmo Propuesto65
    Definir frase, palabra, actual, c Como Cadena;
    Definir i Como Entero;
    Definir existe Como Logico;
    Escribir "Ingrese una frase:";
    Leer frase;
    Escribir "Ingrese la palabra a buscar:";
    Leer palabra;

    frase <- Concatenar(Minusculas(frase), " ");
    palabra <- Minusculas(palabra);
    actual <- "";
    existe <- Falso;

    Para i <- 1 Hasta Longitud(frase) Hacer
        c <- SubCadena(frase, i, i);
        Si c = " " Entonces
            Si actual = palabra Y Longitud(actual) > 0 Entonces
                existe <- Verdadero;
            FinSi
            actual <- "";
        SiNo
            actual <- Concatenar(actual, c);
        FinSi
    FinPara

    Si existe Entonces
        Escribir "La palabra SÍ existe en la frase.";
    SiNo
        Escribir "La palabra NO existe en la frase.";
    FinSi
FinAlgoritmo
