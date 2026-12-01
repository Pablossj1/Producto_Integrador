"""
Propuesto 45: Dado un rango de números (a y b), determine cuántos números capicúa hay (usando Para).
"""

def main():
    a = int(input("Ingrese inicio del rango (a): "))
    b = int(input("Ingrese fin del rango (b): "))
    if a > b:
        a, b = b, a
    cantidad = 0
    for i in range(a, b + 1):
        if i >= 0:
            temp = i
            inv = 0
            while temp > 0:
                inv = inv * 10 + (temp % 10)
                temp //= 10
            if inv == i:
                cantidad += 1
    print(f"\nCantidad de numeros capicua: {cantidad}")


if __name__ == '__main__':
    main()
