"""
Problema 78: Ingrese 6 números en un arreglo de dos dimensiones (matriz) de 3x2 y obtenga la suma de los números ingresados.
"""

def main():
    n = [[0] * 2 for _ in range(3)]
    for i in range(3):
        for j in range(2):
            n[i][j] = int(input(f"Numero ({i},{j}): "))
    s = 0
    for i in range(3):
        for j in range(2):
            s += n[i][j]
    print()
    print(f"Suma: {s}")

if __name__ == '__main__':
    main()
