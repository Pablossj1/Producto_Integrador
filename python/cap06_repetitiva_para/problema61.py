"""
Problema 61: Hallar el cuadrado de un número usando relación N^2 = 1 + 3 + 5 + ... + (2N-1).
"""

def main():
    n = int(input("Numero: "))
    c = 0
    for i in range(1, n + 1):
        c += (2 * i - 1)
    print(f"\nCuadrado: {c}")

if __name__ == "__main__":
    main()
