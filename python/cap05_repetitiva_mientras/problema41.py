"""
Problema 41: Obtener la suma de los primeros N números naturales positivos (Mientras).
"""

def main():
    n = int(input("Numero: "))
    i = 1
    s = 0
    while i <= n:
        s += i
        i += 1
    print(f"\nSuma: {s}")

if __name__ == "__main__":
    main()
