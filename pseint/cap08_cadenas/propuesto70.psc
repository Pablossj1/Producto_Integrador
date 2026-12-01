// Propuesto 70: Desencriptar una frase restando 2 posiciones ASCII
Algoritmo Propuesto70
    Definir frase, desencriptada, tabla, c Como Cadena;
    Definir i, j, pos Como Entero;
    tabla <- " !#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\]^_`abcdefghijklmnopqrstuvwxyz{|}~";
    Escribir "Ingrese la frase encriptada:";
    Leer frase;
    desencriptada <- "";

    Para i <- 1 Hasta Longitud(frase) Hacer
        c <- SubCadena(frase, i, i);
        pos <- 0;
        Para j <- 1 Hasta Longitud(tabla) Hacer
            Si SubCadena(tabla, j, j) = c Entonces
                pos <- j;
            FinSi
        FinPara
        Si pos > 2 Entonces
            desencriptada <- Concatenar(desencriptada, SubCadena(tabla, pos - 2, pos - 2));
        SiNo
            desencriptada <- Concatenar(desencriptada, c);
        FinSi
    FinPara

    Escribir "Frase desencriptada: ", desencriptada;
FinAlgoritmo
