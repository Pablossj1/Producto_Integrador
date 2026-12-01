"""
Propuesto 53: Dados 6 números, almacénelos en un vector, luego obtenga cuántos números múltiplos de n ha ingresado.
"""

def main():
    v = [0] * 6
    for i in range(6):
        v[i] = int(input(f"Numero {i + 1}: "))
    n = int(input("Ingrese el divisor (n): "))
    cantidad = 0
    if n != 0:
        for num in v:
            if num % n == 0:
                cantidad += 1
    print(f"\nCantidad de multiplos de {n}: {cantidad}")


if __name__ == '__main__':
    main()
