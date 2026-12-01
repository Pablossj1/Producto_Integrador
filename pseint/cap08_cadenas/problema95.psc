// Problema 95: Dada una frase, devuelva los espacios en blanco de la frase con *.
Algoritmo Problema95
    // Variables
    Definir f1, f2, ch Como Cadena
    Definir i Como Entero
    // Entrada
    Escribir Sin Saltar "Frase: "
    Leer f1
    // Proceso
    f2 <- ""
    Para i <- 1 Hasta Longitud(f1) Con Paso 1 Hacer
        ch <- SubCadena(f1, i, i)
        Si ch = " " Entonces
            f2 <- Concatenar(f2, "*")
        SiNo
            f2 <- Concatenar(f2, ch)
        FinSi
    FinPara
    // Salida
    Escribir ""
    Escribir "Frase encriptada: ", f2
FinAlgoritmo
