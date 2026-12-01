// Propuesto 71: Área y perímetro de un cuadrado usando un procedimiento
SubProceso Cuadrado(lado, area Por Referencia, perimetro Por Referencia)
    area <- lado * lado;
    perimetro <- 4 * lado;
FinSubProceso

Algoritmo Propuesto71
    Definir lado, area, perimetro Como Real;
    Escribir "Ingrese el lado del cuadrado:";
    Leer lado;
    Cuadrado(lado, area, perimetro);
    Escribir "Área: ", area;
    Escribir "Perímetro: ", perimetro;
FinAlgoritmo
