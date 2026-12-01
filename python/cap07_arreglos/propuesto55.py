"""
Propuesto 55: Ingrese 6 números en un vector y determine cuántos números repetidos existen.
"""

def main():
    v = [0] * 6
    for i in range(6):
        v[i] = int(input(f"Numero {i + 1}: "))
    contado = [False] * 6
    valores_distintos_repetidos = 0
    total_repeticiones = 0
    for i in range(6):
        if not contado[i]:
            ocurrencias = 1
            for j in range(i + 1, 6):
                if v[j] == v[i]:
                    ocurrencias += 1
                    contado[j] = True
            if ocurrencias > 1:
                valores_distintos_repetidos += 1
                total_repeticiones += ocurrencias - 1
    print(f"\nCantidad de valores distintos que se repiten: {valores_distintos_repetidos}")
    print(f"Total de repeticiones excedentes: {total_repeticiones}")


if __name__ == '__main__':
    main()
