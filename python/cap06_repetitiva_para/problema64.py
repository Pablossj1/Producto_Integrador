"""
Problema 64: Calcular suma de la serie s = 1/2 + 2/3 + 3/4 + ... + (n-1)/n.
"""

def main():
    n = int(input("Numero: "))
    s = 0.0
    for i in range(1, n):
        s += i / (i + 1)
    print(f"\nSuma: {s}")

if __name__ == "__main__":
    main()
