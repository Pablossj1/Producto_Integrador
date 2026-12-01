"""
Problema 55: Dado un número entero en base 10, convertir el número a otra base menor que 10 (Mientras).
"""

def main():
    n = int(input("Numero Base 10: "))
    b = int(input("Convertir a base: "))
    i = 0
    r = 0
    while n > 0:
        d = n % b
        n //= b
        i = i * 10 + d

    while i > 0:
        d = i % 10
        i //= 10
        r = r * 10 + d
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
