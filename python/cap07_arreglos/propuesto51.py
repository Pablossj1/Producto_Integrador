"""
Propuesto 51: Dados 4 números, almacénelos en un vector, luego obtenga la suma y el promedio de los valores almacenados.
"""

def main():
    v = [0.0] * 4
    for i in range(4):
        v[i] = float(input(f"Numero {i + 1}: "))
    suma = sum(v)
    promedio = suma / 4.0
    print(f"\nSuma: {suma:.2f}")
    print(f"Promedio: {promedio:.2f}")


if __name__ == '__main__':
    main()
