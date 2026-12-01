"""
Propuesto 42: Obtener la suma y la cantidad de los números divisibles por 3 y 5 a la vez, de los N primeros números naturales.
"""

def main():
    n = int(input("Ingrese N: "))
    suma = 0
    cantidad = 0
    for i in range(1, n + 1):
        if i % 3 == 0 and i % 5 == 0:
            suma += i
            cantidad += 1
    print(f"\nCantidad de divisibles por 3 y 5: {cantidad}")
    print(f"Suma de divisibles por 3 y 5: {suma}")


if __name__ == '__main__':
    main()
