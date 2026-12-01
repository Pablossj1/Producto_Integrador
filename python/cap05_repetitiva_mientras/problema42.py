"""
Problema 42: Dado un rango de números enteros, obtener la cantidad de números enteros que contiene (Mientras).
"""

def main():
    ni = int(input("Num. Inicial: "))
    nf = int(input("Num. Final: "))
    c = 0
    i = ni + 1
    while i < nf:
        c += 1
        i += 1
    print(f"\nCantidad: {c}")

if __name__ == "__main__":
    main()
