"""
Propuesto 52: Dados 4 números, almacénelos en un vector, obtenga el número mayor y menor.
"""

def main():
    v = [0.0] * 4
    for i in range(4):
        v[i] = float(input(f"Numero {i + 1}: "))
    mayor = v[0]
    menor = v[0]
    for i in range(1, 4):
        if v[i] > mayor:
            mayor = v[i]
        if v[i] < menor:
            menor = v[i]
    print(f"\nMayor: {mayor}")
    print(f"Menor: {menor}")


if __name__ == '__main__':
    main()
