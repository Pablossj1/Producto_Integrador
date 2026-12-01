"""
Propuesto 25: Política de descuento al sueldo según Tipo de Tarjeta y Sexo. Calcular monto de descuento y sueldo neto.
"""

def main():
    tipo = input("Tipo de tarjeta (O=Obrero, E=Empleado): ").strip().upper()
    sexo = input("Sexo (H=Hombre, M=Mujer): ").strip().upper()
    sueldo = float(input("Sueldo: "))

    porcentaje = 0.0
    if tipo == "O":
        if sexo == "H":
            porcentaje = 0.15
        elif sexo == "M":
            porcentaje = 0.10
    elif tipo == "E":
        if sexo == "H":
            porcentaje = 0.20
        elif sexo == "M":
            porcentaje = 0.15

    descuento = sueldo * porcentaje
    sueldo_neto = sueldo - descuento
    print(f"\nDescuento: {descuento:.2f}")
    print(f"Sueldo neto: {sueldo_neto:.2f}")

if __name__ == '__main__':
    main()
