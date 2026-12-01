"""
Problema 97: Dados dos números enteros diferentes, devolver el número mayor. Cree una función para resolver el problema.
"""

def mayor(n1, n2):
    m = 0
    if n1 > n2:
        m = n1
    if n2 > n1:
        m = n2
    return m

def main():
    n1 = int(input("Numero 1: "))
    n2 = int(input("Numero 2: "))
    m = mayor(n1, n2)
    print()
    print(f"Mayor: {m}")

if __name__ == '__main__':
    main()
