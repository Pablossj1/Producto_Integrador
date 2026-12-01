"""
Problema 59: Obtener la cantidad de los primeros N números múltiplos de 5 (Para).
"""

def main():
    n = int(input("Numero: "))
    c = 0
    for i in range(1, n + 1, 5):
        c += 1
    print(f"\nCantidad: {c}")

if __name__ == "__main__":
    main()
