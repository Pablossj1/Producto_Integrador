// Propuesto 25: Política de descuento al sueldo según Tipo de Tarjeta y Sexo. Calcular monto de descuento y sueldo neto.
Algoritmo Propuesto25
    Definir tipo, sexo Como Cadena
    Definir sueldo, porcentaje, descuento, sueldo_neto Como Real
    Escribir "Tipo de tarjeta (O=Obrero, E=Empleado): "
    Leer tipo
    Escribir "Sexo (H=Hombre, M=Mujer): "
    Leer sexo
    Escribir "Sueldo: "
    Leer sueldo
    porcentaje <- 0
    Segun Mayusculas(tipo) Hacer
        "O":
            Si Mayusculas(sexo) = "H" Entonces
                porcentaje <- 0.15
            SiNo
                Si Mayusculas(sexo) = "M" Entonces
                    porcentaje <- 0.10
                FinSi
            FinSi
        "E":
            Si Mayusculas(sexo) = "H" Entonces
                porcentaje <- 0.20
            SiNo
                Si Mayusculas(sexo) = "M" Entonces
                    porcentaje <- 0.15
                FinSi
            FinSi
    FinSegun
    descuento <- sueldo * porcentaje
    sueldo_neto <- sueldo - descuento
    Escribir "Descuento: ", descuento
    Escribir "Sueldo neto: ", sueldo_neto
FinAlgoritmo
