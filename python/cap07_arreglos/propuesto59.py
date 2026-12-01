"""
Propuesto 59: Cree una matriz A de 2x2, otra B de 2x2 y obtenga una matriz C = A * B (multiplicación matricial).
"""

def main():
    a = [[0.0] * 2 for _ in range(2)]
    b = [[0.0] * 2 for _ in range(2)]
    c = [[0.0] * 2 for _ in range(2)]
    print("Ingrese matriz A (2x2):")
    for i in range(2):
        for j in range(2):
            a[i][j] = float(input(f"A[{i}][{j}]: "))
    print("Ingrese matriz B (2x2):")
    for i in range(2):
        for j in range(2):
            b[i][j] = float(input(f"B[{i}][{j}]: "))
    for i in range(2):
        for j in range(2):
            c[i][j] = 0.0
            for k in range(2):
                c[i][j] += a[i][k] * b[k][j]
    print("\nMatriz C = A * B:")
    for i in range(2):
        for j in range(2):
            print(f"{c[i][j]:8.2f}", end=" ")
        print()


if __name__ == '__main__':
    main()
