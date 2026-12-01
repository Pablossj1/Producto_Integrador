"""
Propuesto 44: Calcule la suma y la cantidad de números de la serie de Fibonacci menores a N (empezando con 0 y 1).
"""

def main():
    n = int(input("Ingrese N: "))
    a, b = 0, 1
    suma = 0
    cantidad = 0
    serie = []
    while a < n:
        serie.append(str(a))
        suma += a
        cantidad += 1
        a, b = b, a + b
    print(f"\nSerie: {' '.join(serie)}")
    print(f"Cantidad: {cantidad}")
    print(f"Suma: {suma}")


if __name__ == '__main__':
    main()
