"""
Propuesto 26: Una frutería ofrece manzanas con descuento según kilos. Ingresar kilos y precio por kilo, determinar cuánto pagará.
"""

def main():
    kilos = float(input("Kilos de manzanas: "))
    precio = float(input("Precio por kilo: "))

    if kilos <= 2.0:
        porcentaje = 0.0
    elif kilos <= 5.0:
        porcentaje = 0.10
    elif kilos <= 10.0:
        porcentaje = 0.20
    else:
        porcentaje = 0.30

    subtotal = kilos * precio
    descuento = subtotal * porcentaje
    total = subtotal - descuento
    print(f"\nSubtotal: {subtotal:.2f}")
    print(f"Descuento ({porcentaje * 100:.0f}%): {descuento:.2f}")
    print(f"Total a pagar: {total:.2f}")

if __name__ == '__main__':
    main()
