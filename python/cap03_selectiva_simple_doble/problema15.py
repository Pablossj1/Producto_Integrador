"""
Problema 15: Determinar si un número entero es par o impar.
"""

def main():
    n = int(input("Numero: "))
    if n % 2 == 0:
        r = "PAR"
    else:
        r = "IMPAR"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
