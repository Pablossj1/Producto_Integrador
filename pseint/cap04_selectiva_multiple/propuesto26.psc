// Propuesto 26: Una frutería ofrece manzanas con descuento según kilos. Ingresar kilos y precio por kilo, determinar cuánto pagará.
Algoritmo Propuesto26
    Definir kilos, precio, porcentaje, subtotal, descuento, total Como Real
    Escribir "Kilos de manzanas: "
    Leer kilos
    Escribir "Precio por kilo: "
    Leer precio
    Si kilos <= 2 Entonces
        porcentaje <- 0
    SiNo
        Si kilos <= 5 Entonces
            porcentaje <- 0.10
        SiNo
            Si kilos <= 10 Entonces
                porcentaje <- 0.20
            SiNo
                porcentaje <- 0.30
            FinSi
        FinSi
    FinSi
    subtotal <- kilos * precio
    descuento <- subtotal * porcentaje
    total <- subtotal - descuento
    Escribir "Subtotal: ", subtotal
    Escribir "Descuento: ", descuento
    Escribir "Total a pagar: ", total
FinAlgoritmo
