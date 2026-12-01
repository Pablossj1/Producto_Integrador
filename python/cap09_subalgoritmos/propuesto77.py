"""
Propuesto 77: Descuento o recargo según tipo de cliente y forma de pago usando funciones
"""

def descuento(tipo):
    if tipo == "G":
        return 0.15
    elif tipo == "A":
        return 0.20
    return 0.0


def recargo(tipo):
    if tipo == "G":
        return 0.10
    elif tipo == "A":
        return 0.05
    return 0.0


def main():
    monto = float(input("Ingrese el monto de compra: "))
    tipo = input("Tipo de cliente (G: General, A: Afiliado): ").strip().upper()
    forma = input("Forma de pago (C: Contado, P: Plazos): ").strip().upper()

    if forma == "C":
        ajuste = monto * descuento(tipo)
        total = monto - ajuste
        print(f"Descuento aplicado: {ajuste:.2f}")
        print(f"Total a pagar: {total:.2f}")
    elif forma == "P":
        ajuste = monto * recargo(tipo)
        total = monto + ajuste
        print(f"Recargo aplicado: {ajuste:.2f}")
        print(f"Total a pagar: {total:.2f}")
    else:
        print("Forma de pago inválida.")


if __name__ == '__main__':
    main()
