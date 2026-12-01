"""
Problema 85: Almacene 9 números en una matriz de 3x3 y obtenga los números ordenados.
"""

def main():
    n = [[0] * 3 for _ in range(3)]
    for i in range(3):
        for j in range(3):
            n[i][j] = int(input(f"Numero ({i},{j}): "))
    o = [0] * 9
    x = 0
    for i in range(3):
        for j in range(3):
            o[x] = n[i][j]
            x += 1
    ls = len(o) - 1
    for i in range(ls):
        for j in range(ls):
            if o[j] > o[j + 1]:
                o[j], o[j + 1] = o[j + 1], o[j]
    x = 0
    for i in range(3):
        for j in range(3):
            n[i][j] = o[x]
            x += 1
    print()
    print("Ordenado")
    for i in range(3):
        for j in range(3):
            print(f"Numero ({i},{j}): {n[i][j]}")

if __name__ == '__main__':
    main()
