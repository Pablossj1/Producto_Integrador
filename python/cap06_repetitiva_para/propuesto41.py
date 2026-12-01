"""
Propuesto 41: Calcule la suma de los cuadrados y cubos de los N primeros números naturales (1..N).
"""

def main():
    n = int(input("Ingrese N: "))
    suma_cuadrados = 0
    suma_cubos = 0
    for i in range(1, n + 1):
        suma_cuadrados += i * i
        suma_cubos += i * i * i
    print(f"\nSuma de cuadrados: {suma_cuadrados}")
    print(f"Suma de cubos: {suma_cubos}")


if __name__ == '__main__':
    main()
