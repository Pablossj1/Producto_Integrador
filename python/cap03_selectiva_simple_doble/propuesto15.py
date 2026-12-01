"""
Propuesto 15: Ordenar tres números enteros en forma ascendente y descendente
"""

def main():
    a = int(input("Ingrese el primer número entero: "))
    b = int(input("Ingrese el segundo número entero: "))
    c = int(input("Ingrese el tercer número entero: "))
    if a > b:
        a, b = b, a
    if a > c:
        a, c = c, a
    if b > c:
        b, c = c, b
    print(f"Ascendente: {a}, {b}, {c}")
    print(f"Descendente: {c}, {b}, {a}")


if __name__ == '__main__':
    main()
