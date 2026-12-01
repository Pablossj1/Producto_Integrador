"""
Problema 56: Obtener la suma de los primeros N números naturales positivos (Para).
"""

def main():
    n = int(input("Numero: "))
    s = sum(range(1, n + 1))
    print(f"\nSuma: {s}")

if __name__ == "__main__":
    main()
