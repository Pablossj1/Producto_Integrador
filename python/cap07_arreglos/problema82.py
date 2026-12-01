"""
Problema 82: Dado la matriz A de 2x2, la matriz B de 2x2; obtenga la suma de dichas matriz.
"""

def main():
    a = [[0] * 2 for _ in range(2)]
    b = [[0] * 2 for _ in range(2)]
    c = [[0] * 2 for _ in range(2)]
    print("Arreglos A:")
    print("===========")
    for i in range(2):
        for j in range(2):
            a[i][j] = int(input(f"Numero ({i},{j}): "))
    print()
    print("Arreglos B:")
    print("===========")
    for i in range(2):
        for j in range(2):
            b[i][j] = int(input(f"Numero ({i},{j}): "))
    for i in range(2):
        for j in range(2):
            c[i][j] = a[i][j] + b[i][j]
    print()
    print("Arreglos C:")
    print("===========")
    for i in range(2):
        for j in range(2):
            print(f"Numero ({i},{j}): {c[i][j]}")

if __name__ == '__main__':
    main()
