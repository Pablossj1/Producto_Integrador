"""
Propuesto 18: Comparar dos números enteros a y b
"""

def main():
    a = int(input("Ingrese el primer número entero (a): "))
    b = int(input("Ingrese el segundo número entero (b): "))
    if a > b:
        print("a es mayor que b")
    elif b > a:
        print("b es mayor que a")
    else:
        print("a es igual a b")


if __name__ == '__main__':
    main()
