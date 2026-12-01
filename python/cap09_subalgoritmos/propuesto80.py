"""
Propuesto 80: Multiplicación de dos matrices 2x2 usando una función
"""

def multiplicar_matrices(a, b):
    c = [[0.0, 0.0], [0.0, 0.0]]
    for i in range(2):
        for j in range(2):
            c[i][j] = a[i][0] * b[0][j] + a[i][1] * b[1][j]
    return c


def main():
    a = [[0.0, 0.0], [0.0, 0.0]]
    b = [[0.0, 0.0], [0.0, 0.0]]
    print("Ingrese los elementos de la matriz A (2x2):")
    for i in range(2):
        for j in range(2):
            a[i][j] = float(input(f"A[{i}][{j}]: "))
    print("Ingrese los elementos de la matriz B (2x2):")
    for i in range(2):
        for j in range(2):
            b[i][j] = float(input(f"B[{i}][{j}]: "))

    c = multiplicar_matrices(a, b)
    print("Matriz resultante C = A * B:")
    for fila in c:
        print(f"{fila[0]:.2f}\t{fila[1]:.2f}")


if __name__ == '__main__':
    main()
