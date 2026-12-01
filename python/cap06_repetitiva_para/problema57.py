"""
Problema 57: Dado un rango de números enteros, obtener la cantidad de números enteros que contiene (Para).
"""

def main():
    ni = int(input("Num. Inicial: "))
    nf = int(input("Num. Final: "))
    ni += 1
    nf -= 1
    c = 0
    for i in range(ni, nf + 1):
        c += 1
    print(f"\nCantidad: {c}")

if __name__ == "__main__":
    main()
