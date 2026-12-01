"""
Problema 43: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Mientras).
"""

def main():
    ni = int(input("Num. Inicial: "))
    nf = int(input("Num. Final: "))
    cp = 0
    i = ni + 1
    while i < nf:
        if i % 2 == 0:
            cp += 1
        i += 1
    print(f"\nCant. Pares: {cp}")

if __name__ == "__main__":
    main()
