"""
Propuesto 12: Devolver el número menor de dos números enteros
"""

def main():
    a = int(input("Ingrese el primer número entero: "))
    b = int(input("Ingrese el segundo número entero: "))
    menor = a if a < b else b
    print(f"El número menor es: {menor}")


if __name__ == '__main__':
    main()
