"""
Propuesto 58: En una matriz de 2x3 ingrese 6 números, multiplique su contenido por un valor K y obtenga la suma de la matriz resultante.
"""

def main():
    m = [[0.0] * 3 for _ in range(2)]
    for i in range(2):
        for j in range(3):
            m[i][j] = float(input(f"Matriz[{i}][{j}]: "))
    k = float(input("Valor K: "))
    suma = 0.0
    print("\nMatriz resultante:")
    for i in range(2):
        for j in range(3):
            m[i][j] *= k
            suma += m[i][j]
            print(f"{m[i][j]:8.2f}", end=" ")
        print()
    print(f"\nSuma de la matriz resultante: {suma:.2f}")


if __name__ == '__main__':
    main()
