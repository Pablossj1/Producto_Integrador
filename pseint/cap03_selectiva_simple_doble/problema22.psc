// Problema 22: Descuento o recargo según tipo de cliente (G/A) y forma de pago (C/P).
Algoritmo Problema22
    Definir DESC_G, DESC_A, REC_G, REC_A, mc, m, tp Como Real
    Definir tc, fp, r Como Cadena
    DESC_G <- 0.15
    DESC_A <- 0.2
    REC_G <- 0.1
    REC_A <- 0.05
    Escribir "Monto de compra: "
    Leer mc
    Escribir "Tipo de cliente: "
    Leer tc
    Escribir "Forma de pago: "
    Leer fp
    Si Mayusculas(tc) = "G" Entonces
        Si Mayusculas(fp) = "C" Entonces
            m <- mc * DESC_G
            tp <- mc - m
            r <- "DESCUENTO 15%"
        SiNo
            m <- mc * REC_G
            tp <- mc + m
            r <- "RECARGA 10%"
        FinSi
    SiNo
        Si Mayusculas(fp) = "C" Entonces
            m <- mc * DESC_A
            tp <- mc - m
            r <- "DESCUENTO 20%"
        SiNo
            m <- mc * REC_A
            tp <- mc + m
            r <- "RECARGA 5%"
        FinSi
    FinSi
    Escribir ""
    Escribir r, ": ", m
    Escribir "Total a pagar: ", tp
FinAlgoritmo
