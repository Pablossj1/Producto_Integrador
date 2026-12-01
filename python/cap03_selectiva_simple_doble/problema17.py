"""
Problema 17: Dado un número, devolver el doble si el número no es par; caso contrario, el triple.
"""

def main():
    n = int(input("Numero: "))
    if not (n % 2 == 0):
        r = n * 2
    else:
        r = n * 3
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
