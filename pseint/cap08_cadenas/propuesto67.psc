// Propuesto 67: Contar cuántas palabras palíndromos hay en una frase
Algoritmo Propuesto67
    Definir frase, palabra, inv, c Como Cadena;
    Definir i, j, contador Como Entero;
    Escribir "Ingrese una frase:";
    Leer frase;

    frase <- Concatenar(Minusculas(frase), " ");
    palabra <- "";
    contador <- 0;

    Para i <- 1 Hasta Longitud(frase) Hacer
        c <- SubCadena(frase, i, i);
        Si c = " " Entonces
            Si Longitud(palabra) > 0 Entonces
                inv <- "";
                Para j <- Longitud(palabra) Hasta 1 Con Paso -1 Hacer
                    inv <- Concatenar(inv, SubCadena(palabra, j, j));
                FinPara
                Si palabra = inv Entonces
                    contador <- contador + 1;
                FinSi
                palabra <- "";
            FinSi
        SiNo
            palabra <- Concatenar(palabra, c);
        FinSi
    FinPara

    Escribir "Cantidad de palabras palíndromos: ", contador;
FinAlgoritmo
