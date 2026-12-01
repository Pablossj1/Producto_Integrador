"""
Problema 44: Obtener la cantidad de los primeros N números múltiplos de 5 (Mientras).
"""

def main():
    n = int(input("Numero: "))
    c = 0
    i = 1
    while i <= n:
        if i % 5 == 0:
            c += 1
        i += 1
    print(f"\nCantidad: {c}")

if __name__ == "__main__":
    main()
