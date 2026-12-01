// Propuesto 64: Determinar si una letra está en minúscula o mayúscula
Algoritmo Propuesto64
    Definir entrada, letra Como Cadena;
    Escribir "Ingrese una letra:";
    Leer entrada;
    Si Longitud(entrada) = 0 Entonces
        Escribir "No se ingresó ningún carácter.";
    SiNo
        letra <- SubCadena(entrada, 1, 1);
        Si letra = Mayusculas(letra) Y letra <> Minusculas(letra) Entonces
            Escribir "La letra ", letra, " está en MAYÚSCULA.";
        SiNo
            Si letra = Minusculas(letra) Y letra <> Mayusculas(letra) Entonces
                Escribir "La letra ", letra, " está en minúscula.";
            SiNo
                Escribir "El carácter ", letra, " no es una letra.";
            FinSi
        FinSi
    FinSi
FinAlgoritmo
