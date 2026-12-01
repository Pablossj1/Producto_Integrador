"""
Propuesto 39: Dados 2 números, obtener el MCD (máximo común divisor) usando el método de Euclides (divisiones sucesivas).
"""

def main():
    a = int(input("Primer numero: "))
    b = int(input("Segundo numero: "))
    x = abs(a)
    y = abs(b)
    while y != 0:
        r = x % y
        x = y
        y = r

    print(f"\nMCD (Euclides): {x}")

if __name__ == '__main__':
    main()
