"""
Problema 60: Obtener la suma de pares e impares de los primeros N números enteros positivos (Para).
"""

def main():
    n = int(input("Numero: "))
    si = 0
    for i in range(1, n + 1, 2):
        si += i
    sp = 0
    for i in range(2, n + 1, 2):
        sp += i
    print(f"\nSuma pares: {sp}")
    print(f"Suma impares: {si}")

if __name__ == "__main__":
    main()
