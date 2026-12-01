// Problema 88: Dado un carácter devolver su código ASCII.
Algoritmo Problema88
    // Variables
    Definir c Como Caracter
    Definir a Como Entero
    // Entrada
    Escribir Sin Saltar "Caracter: "
    Leer c
    // Proceso en PSeInt (representación del código ASCII)
    // PSeInt no posee función nativa ord(), pero se puede calcular comparando caracteres comunes
    a <- 0
    Segun c Hacer
        '0': a <- 48; '1': a <- 49; '2': a <- 50; '3': a <- 51; '4': a <- 52;
        '5': a <- 53; '6': a <- 54; '7': a <- 55; '8': a <- 56; '9': a <- 57;
        'A': a <- 65; 'B': a <- 66; 'C': a <- 67; 'D': a <- 68; 'E': a <- 69;
        'F': a <- 70; 'G': a <- 71; 'H': a <- 72; 'I': a <- 73; 'J': a <- 74;
        'K': a <- 75; 'L': a <- 76; 'M': a <- 77; 'N': a <- 78; 'O': a <- 79;
        'P': a <- 80; 'Q': a <- 81; 'R': a <- 82; 'S': a <- 83; 'T': a <- 84;
        'U': a <- 85; 'V': a <- 86; 'W': a <- 87; 'X': a <- 88; 'Y': a <- 89; 'Z': a <- 90;
        'a': a <- 97; 'b': a <- 98; 'c': a <- 99; 'd': a <- 100; 'e': a <- 101;
        'f': a <- 102; 'g': a <- 103; 'h': a <- 104; 'i': a <- 105; 'j': a <- 106;
        'k': a <- 107; 'l': a <- 108; 'm': a <- 109; 'n': a <- 110; 'o': a <- 111;
        'p': a <- 112; 'q': a <- 113; 'r': a <- 114; 's': a <- 115; 't': a <- 116;
        'u': a <- 117; 'v': a <- 118; 'w': a <- 119; 'x': a <- 120; 'y': a <- 121; 'z': a <- 122;
        De Otro Modo:
            a <- 32
    FinSegun
    // Salida
    Escribir ""
    Escribir "ASCII: ", a
FinAlgoritmo
