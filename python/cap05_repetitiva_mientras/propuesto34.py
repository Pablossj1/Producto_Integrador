"""
Propuesto 34: Dado un número entero, determinar cuántos dígitos 0 contiene.
"""

def main():
    n = int(input("Numero entero: "))
    temp = abs(n)
    if temp == 0:
        ceros = 1
    else:
        ceros = 0
        while temp > 0:
            if temp % 10 == 0:
                ceros += 1
            temp //= 10

    print(f"\nCantidad de digitos 0: {ceros}")

if __name__ == '__main__':
    main()
