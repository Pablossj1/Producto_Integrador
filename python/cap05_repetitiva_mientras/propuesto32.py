"""
Propuesto 32: Dado un rango de números enteros (a y b), obtener la cantidad de números pares e impares que contiene el rango, sin considerar los múltiplos de 5.
"""

def main():
    a = int(input("Inicio del rango (a): "))
    b = int(input("Fin del rango (b): "))
    if a > b:
        a, b = b, a

    pares = 0
    impares = 0
    i = a
    while i <= b:
        if i % 5 != 0:
            if i % 2 == 0:
                pares += 1
            else:
                impares += 1
        i += 1

    print(f"\nCantidad de pares (sin multiplos de 5): {pares}")
    print(f"Cantidad de impares (sin multiplos de 5): {impares}")

if __name__ == '__main__':
    main()
