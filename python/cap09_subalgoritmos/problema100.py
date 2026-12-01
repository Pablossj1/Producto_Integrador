"""
Problema 100: Crear un algoritmo para hallar el factorial de un número. Cree una función para resolver el problema.
"""

def factorial(num):
    f = 1
    for i in range(1, num + 1):
        f *= i
    return f

def main():
    n = int(input("Numero: "))
    f = factorial(n)
    print()
    print(f"Factorial: {f}")

if __name__ == '__main__':
    main()
