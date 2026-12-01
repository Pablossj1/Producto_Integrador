"""
Propuesto 5: Porcentaje de cuatro números enteros respecto a su suma
"""

def main():
    n1 = int(input("Ingrese el primer número entero: "))
    n2 = int(input("Ingrese el segundo número entero: "))
    n3 = int(input("Ingrese el tercer número entero: "))
    n4 = int(input("Ingrese el cuarto número entero: "))
    suma = n1 + n2 + n3 + n4
    if suma == 0:
        print("Error: La suma de los 4 números es 0, no se puede calcular el porcentaje.")
        return
    p1 = (n1 * 100.0) / suma
    p2 = (n2 * 100.0) / suma
    p3 = (n3 * 100.0) / suma
    p4 = (n4 * 100.0) / suma
    print(f"Suma total: {suma}")
    print(f"Porcentaje 1: {p1:.2f}%")
    print(f"Porcentaje 2: {p2:.2f}%")
    print(f"Porcentaje 3: {p3:.2f}%")
    print(f"Porcentaje 4: {p4:.2f}%")


if __name__ == '__main__':
    main()
