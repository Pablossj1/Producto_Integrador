"""
Problema 80: Almacene en una matriz de 3x2, 6 números y obtenga la cantidad de pares e impares.
"""

def main():
    n = [[0] * 2 for _ in range(3)]
    for i in range(3):
        for j in range(2):
            n[i][j] = int(input(f"Numero ({i},{j}): "))
    cp = 0
    ci = 0
    for i in range(3):
        for j in range(2):
            if n[i][j] % 2 == 0:
                cp += 1
            else:
                ci += 1
    print()
    print(f"Cant. Pares: {cp}")
    print(f"Cant. Impares: {ci}")

if __name__ == '__main__':
    main()
