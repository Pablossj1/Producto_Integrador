"""
Problema 79: Ingrese 12 números en un arreglo bidimensional (matriz) de 4x3, y obtenga la suma de cada columna.
"""

def main():
    n = [[0] * 3 for _ in range(4)]
    for i in range(4):
        for j in range(3):
            n[i][j] = int(input(f"Numero ({i},{j}): "))
    s0, s1, s2 = 0, 0, 0
    for i in range(4):
        s0 += n[i][0]
        s1 += n[i][1]
        s2 += n[i][2]
    print()
    print(f"Suma Col. 0: {s0}")
    print(f"Suma Col. 1: {s1}")
    print(f"Suma Col. 2: {s2}")

if __name__ == '__main__':
    main()
