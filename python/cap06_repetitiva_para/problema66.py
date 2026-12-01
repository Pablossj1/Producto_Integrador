"""
Problema 66: Hallar cuántos múltiplos de M hay en un rango de números enteros.
"""

def main():
    ni = int(input("Num. Inicial: "))
    nf = int(input("Num. Final: "))
    nm = int(input("Num. Multiplo: "))
    c = 0
    for i in range(ni, nf + 1):
        if i % nm == 0:
            c += 1
    print(f"\nCantidad: {c}")

if __name__ == "__main__":
    main()
