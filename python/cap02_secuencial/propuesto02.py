"""
Propuesto 2: Cantidad de números enteros incluidos entre dos enteros
"""

def main():
    a = int(input("Ingrese el primer número entero (a): "))
    b = int(input("Ingrese el segundo número entero (b): "))
    cantidad = abs(b - a) - 1 if a != b else 0
    print(f"Cantidad de números enteros incluidos entre {a} y {b}: {cantidad}")


if __name__ == '__main__':
    main()
