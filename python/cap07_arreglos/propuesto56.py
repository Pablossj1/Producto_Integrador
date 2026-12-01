"""
Propuesto 56: Ingrese 6 números en una matriz de 3x2 y obtenga la suma de cada fila.
"""

def main():
    m = [[0.0] * 2 for _ in range(3)]
    for i in range(3):
        for j in range(2):
            m[i][j] = float(input(f"Matriz[{i}][{j}]: "))
    print()
    for i in range(3):
        suma_fila = sum(m[i])
        print(f"Suma fila {i + 1}: {suma_fila:.2f}")


if __name__ == '__main__':
    main()
