// Propuesto 77: Descuento o recargo según tipo de cliente y forma de pago usando funciones
Funcion tasa <- Descuento(tipo)
    Definir tasa Como Real;
    Si tipo = "G" Entonces
        tasa <- 0.15;
    SiNo
        Si tipo = "A" Entonces
            tasa <- 0.20;
        SiNo
            tasa <- 0;
        FinSi
    FinSi
FinFuncion

Funcion tasa <- Recargo(tipo)
    Definir tasa Como Real;
    Si tipo = "G" Entonces
        tasa <- 0.10;
    SiNo
        Si tipo = "A" Entonces
            tasa <- 0.05;
        SiNo
            tasa <- 0;
        FinSi
    FinSi
FinFuncion

Algoritmo Propuesto77
    Definir monto, ajuste, total Como Real;
    Definir tipo, forma Como Cadena;
    Escribir "Ingrese el monto de compra:";
    Leer monto;
    Escribir "Tipo de cliente (G: General, A: Afiliado):";
    Leer tipo;
    Escribir "Forma de pago (C: Contado, P: Plazos):";
    Leer forma;

    tipo <- Mayusculas(tipo);
    forma <- Mayusculas(forma);

    Si forma = "C" Entonces
        ajuste <- monto * Descuento(tipo);
        total <- monto - ajuste;
        Escribir "Descuento aplicado: ", ajuste;
        Escribir "Total a pagar: ", total;
    SiNo
        Si forma = "P" Entonces
            ajuste <- monto * Recargo(tipo);
            total <- monto + ajuste;
            Escribir "Recargo aplicado: ", ajuste;
            Escribir "Total a pagar: ", total;
        SiNo
            Escribir "Forma de pago inválida.";
        FinSi
    FinSi
FinAlgoritmo
