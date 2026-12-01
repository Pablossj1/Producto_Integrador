"""
Problema 2: Hallar el cociente y el residuo (resto) de dos números enteros.
"""

def main():
    n1 = int(input("Numero 1: "))
    n2 = int(input("Numero 2: "))
    c = n1 // n2
    r = n1 % n2
    print(f"\nCociente: {c}")
    print(f"Residuo: {r}")

if __name__ == "__main__":
    main()
