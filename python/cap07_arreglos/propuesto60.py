"""
Propuesto 60: Cree una matriz de 4x3 y obtenga los números mayores de cada columna.
"""

def main():
    m = [[0.0] * 3 for _ in range(4)]
    for i in range(4):
        for j in range(3):
            m[i][j] = float(input(f"Matriz[{i}][{j}]: "))
    print()
    for j in range(3):
        mayor = m[0][j]
        for i in range(1, 4):
            if m[i][j] > mayor:
                mayor = m[i][j]
        print(f"Mayor de columna {j + 1}: {mayor}")


if __name__ == '__main__':
    main()
