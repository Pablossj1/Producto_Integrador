// Problema 92: Según las siguientes especificaciones, genere un código basado en el nombre ingresado. 1.er carácter del código: Primer carácter del nombre. 2.o carácter del código: Tercer carácter del nombre. 3.er carácter del código: Último carácter del nombre. 4.o carácter del código: Cantidad de caracteres del nombre.
Algoritmo Problema92
    // Variables
    Definir p, t, u, l, n, c Como Cadena
    // Entrada
    Escribir Sin Saltar "Nombre: "
    Leer n
    // Proceso
    p <- SubCadena(n, 1, 1)
    Si Longitud(n) >= 3 Entonces
        t <- SubCadena(n, 3, 3)
    SiNo
        t <- ""
    FinSi
    u <- SubCadena(n, Longitud(n), Longitud(n))
    l <- ConvertirATexto(Longitud(n))
    c <- Mayusculas(Concatenar(Concatenar(Concatenar(p, t), u), l))
    // Salida
    Escribir ""
    Escribir "Codigo: ", c
FinAlgoritmo
