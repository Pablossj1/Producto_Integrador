// Propuesto 68: Determinar cuántas palabras se repiten en una frase
Algoritmo Propuesto68
    Definir frase, palabra, c Como Cadena;
    Definir palabras Como Cadena;
    Definir conteo Como Entero;
    Definir i, j, n, repetidas Como Entero;
    Definir encontrada Como Logico;
    Dimension palabras[100];
    Dimension conteo[100];

    Escribir "Ingrese una frase:";
    Leer frase;

    frase <- Concatenar(Minusculas(frase), " ");
    palabra <- "";
    n <- 0;

    Para i <- 1 Hasta Longitud(frase) Hacer
        c <- SubCadena(frase, i, i);
        Si c = " " Entonces
            Si Longitud(palabra) > 0 Entonces
                encontrada <- Falso;
                Para j <- 1 Hasta n Hacer
                    Si palabras[j] = palabra Entonces
                        conteo[j] <- conteo[j] + 1;
                        encontrada <- Verdadero;
                    FinSi
                FinPara
                Si No encontrada Entonces
                    n <- n + 1;
                    palabras[n] <- palabra;
                    conteo[n] <- 1;
                FinSi
                palabra <- "";
            FinSi
        SiNo
            palabra <- Concatenar(palabra, c);
        FinSi
    FinPara

    repetidas <- 0;
    Para i <- 1 Hasta n Hacer
        Si conteo[i] > 1 Entonces
            repetidas <- repetidas + 1;
        FinSi
    FinPara

    Escribir "Cantidad de palabras que se repiten: ", repetidas;
FinAlgoritmo
