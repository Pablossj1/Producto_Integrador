"""
Problema 7: Determinar la suma de los N primeros números enteros positivos.
"""

def main():
    n = int(input("Numero: "))
    s = (n * (n + 1)) // 2
    print(f"\nSuma: {s}")

if __name__ == "__main__":
    main()
