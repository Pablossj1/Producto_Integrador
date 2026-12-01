"""
Propuesto 57: Ingrese 6 números en una matriz de 3x2 y obtenga el promedio aritmético.
"""

def main():
    m = [[0.0] * 2 for _ in range(3)]
    suma = 0.0
    for i in range(3):
        for j in range(2):
            m[i][j] = float(input(f"Matriz[{i}][{j}]: "))
            suma += m[i][j]
    promedio = suma / 6.0
    print(f"\nPromedio aritmetico: {promedio:.2f}")


if __name__ == '__main__':
    main()
