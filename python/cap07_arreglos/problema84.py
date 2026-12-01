"""
Problema 84: Ingrese 6 números en una matriz de 3x2 y ordene los números de cada columna.
"""

def main():
    n = [[0] * 2 for _ in range(3)]
    for i in range(3):
        for j in range(2):
            n[i][j] = int(input(f"Numero ({i},{j}): "))
    ls = 2
    for i in range(ls):
        for j in range(ls):
            if n[j][0] > n[j + 1][0]:
                n[j][0], n[j + 1][0] = n[j + 1][0], n[j][0]
            if n[j][1] > n[j + 1][1]:
                n[j][1], n[j + 1][1] = n[j + 1][1], n[j][1]
    print()
    print("Ordenado por columnas")
    for i in range(3):
        for j in range(2):
            print(f"Numero ({i},{j}): {n[i][j]}")

if __name__ == '__main__':
    main()
