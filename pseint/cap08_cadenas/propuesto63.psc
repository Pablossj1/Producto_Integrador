// Propuesto 63: Reemplazar espacios en blanco por asteriscos
Algoritmo Propuesto63
    Definir frase, resultado, c Como Cadena;
    Definir i Como Entero;
    Escribir "Ingrese una frase:";
    Leer frase;
    resultado <- "";
    Para i <- 1 Hasta Longitud(frase) Hacer
        c <- SubCadena(frase, i, i);
        Si c = " " Entonces
            resultado <- Concatenar(resultado, "*");
        SiNo
            resultado <- Concatenar(resultado, c);
        FinSi
    FinPara
    Escribir "Resultado: ", resultado;
FinAlgoritmo
