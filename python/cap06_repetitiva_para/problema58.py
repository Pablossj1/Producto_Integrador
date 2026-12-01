"""
Problema 58: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Para).
"""

def main():
    ni = int(input("Num. Inicial: "))
    nf = int(input("Num. Final: "))
    ni += 1
    nf -= 1
    cp = 0
    for i in range(ni, nf + 1):
        if i % 2 == 0:
            cp += 1
    print(f"\nCant. Pares: {cp}")

if __name__ == "__main__":
    main()
