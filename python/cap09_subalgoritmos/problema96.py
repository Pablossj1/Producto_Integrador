"""
Problema 96: Dados dos números enteros, hallar la suma. Cree una función para resolver el problema.
"""

def sumar(num1, num2):
    return num1 + num2

def main():
    n1 = int(input("Numero 1: "))
    n2 = int(input("Numero 2: "))
    s = sumar(n1, n2)
    print()
    print(f"Suma: {s}")

if __name__ == '__main__':
    main()
