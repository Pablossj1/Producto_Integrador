// Propuesto 75: Clasificar un carácter usando un procedimiento
SubProceso ClasificarCaracter(c, tipo Por Referencia)
    Definir lower Como Cadena;
    lower <- Minusculas(c);
    Si lower = "a" O lower = "e" O lower = "i" O lower = "o" O lower = "u" Entonces
        tipo <- "Vocal";
    SiNo
        Si c = Mayusculas(c) Y c <> Minusculas(c) Entonces
            tipo <- "Letra mayúscula";
        SiNo
            Si c = Minusculas(c) Y c <> Mayusculas(c) Entonces
                tipo <- "Letra minúscula";
            SiNo
                Si c >= "0" Y c <= "9" Entonces
                    tipo <- "Número";
                SiNo
                    tipo <- "Símbolo";
                FinSi
            FinSi
        FinSi
    FinSi
FinSubProceso

Algoritmo Propuesto75
    Definir entrada, c, tipo Como Cadena;
    Escribir "Ingrese un carácter:";
    Leer entrada;
    Si Longitud(entrada) = 0 Entonces
        Escribir "No se ingresó ningún carácter.";
    SiNo
        c <- SubCadena(entrada, 1, 1);
        ClasificarCaracter(c, tipo);
        Escribir "El carácter ", c, " es: ", tipo;
    FinSi
FinAlgoritmo
