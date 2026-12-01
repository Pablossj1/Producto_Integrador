"""
Propuesto 37: Dado un rango de números (a y b), determine cuántos números primos contiene.
"""

def main():
    a = int(input("Inicio del rango (a): "))
    b = int(input("Fin del rango (b): "))
    if a > b:
        a, b = b, a

    cantidad = 0
    num = a
    while num <= b:
        if num >= 2:
            es_primo = True
            d = 2
            while d * d <= num and es_primo:
                if num % d == 0:
                    es_primo = False
                d += 1
            if es_primo:
                cantidad += 1
        num += 1

    print(f"\nCantidad de numeros primos en [{a}, {b}]: {cantidad}")

if __name__ == '__main__':
    main()
