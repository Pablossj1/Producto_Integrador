"""
Propuesto 31: Obtener el factorial de un número (1 * 2 * ... * N) usando Mientras.
"""

def main():
    n = int(input("Numero N: "))
    if n < 0:
        print("\nEl factorial no esta definido para numeros negativos.")
    else:
        fact = 1
        i = 1
        while i <= n:
            fact *= i
            i += 1
        print(f"\nFactorial de {n}: {fact}")

if __name__ == '__main__':
    main()
