"""
Problema 83: Ingrese 6 números en una matriz de 3x2 y obtenga el numero mayor ingresado.
"""

def main():
    n = [[0] * 2 for _ in range(3)]
    for i in range(3):
        for j in range(2):
            n[i][j] = int(input(f"Numero ({i},{j}): "))
    m = n[0][0]
    for i in range(3):
        for j in range(2):
            if n[i][j] > m:
                m = n[i][j]
    print()
    print(f"Mayor: {m}")

if __name__ == '__main__':
    main()
