// Problema 87: Ingrese su nombre y apellido, y obtenga esa información en mayúscula y separada por una coma: XXXXX, XXXXX.
Algoritmo Problema87
    // Variables
    Definir nom, ape, nomape Como Cadena
    // Entrada
    Escribir Sin Saltar "Nombre: "
    Leer nom
    Escribir Sin Saltar "Apellido: "
    Leer ape
    // Proceso
    nomape <- Mayusculas(Concatenar(Concatenar(nom, ", "), ape))
    // Salida
    Escribir ""
    Escribir "Nombre y Apellido: ", nomape
FinAlgoritmo
