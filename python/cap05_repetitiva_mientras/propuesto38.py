"""
Propuesto 38: Dado un rango de números (a y b), determine cuántos números capicúa hay.
"""

def main():
    a = int(input("Inicio del rango (a): "))
    b = int(input("Fin del rango (b): "))
    if a > b:
        a, b = b, a

    cantidad = 0
    num = a
    while num <= b:
        if num >= 0:
            temp = num
            inv = 0
            while temp > 0:
                inv = inv * 10 + (temp % 10)
                temp //= 10
            if inv == num:
                cantidad += 1
        num += 1

    print(f"\nCantidad de numeros capicua en [{a}, {b}]: {cantidad}")

if __name__ == '__main__':
    main()
