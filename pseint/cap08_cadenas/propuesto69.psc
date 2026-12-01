// Propuesto 69: Encriptar una frase sumando 2 posiciones ASCII
Algoritmo Propuesto69
    Definir frase, encriptada, tabla, c Como Cadena;
    Definir i, j, pos Como Entero;
    tabla <- " !#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\]^_`abcdefghijklmnopqrstuvwxyz{|}~";
    Escribir "Ingrese la frase a encriptar:";
    Leer frase;
    encriptada <- "";

    Para i <- 1 Hasta Longitud(frase) Hacer
        c <- SubCadena(frase, i, i);
        pos <- 0;
        Para j <- 1 Hasta Longitud(tabla) Hacer
            Si SubCadena(tabla, j, j) = c Entonces
                pos <- j;
            FinSi
        FinPara
        Si pos > 0 Y pos + 2 <= Longitud(tabla) Entonces
            encriptada <- Concatenar(encriptada, SubCadena(tabla, pos + 2, pos + 2));
        SiNo
            encriptada <- Concatenar(encriptada, c);
        FinSi
    FinPara

    Escribir "Frase encriptada: ", encriptada;
FinAlgoritmo
