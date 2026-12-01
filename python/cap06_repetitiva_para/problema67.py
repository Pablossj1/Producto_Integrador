"""
Problema 67: Crear un algoritmo para hallar el factorial de un número (Para).
"""

def main():
    n = int(input("Numero: "))
    f = 1
    for i in range(1, n + 1):
        f *= i
    print(f"\nFactorial: {f}")

if __name__ == "__main__":
    main()
