"""
Problema 46: Dado un número, determinar la cantidad de dígitos pares que contiene (Mientras).
"""

def main():
    n = int(input("Numero: "))
    c = 0
    while n > 0:
        d = n % 10
        if d % 2 == 0:
            c += 1
        n //= 10
    print(f"\nCant. Digito pares: {c}")

if __name__ == "__main__":
    main()
