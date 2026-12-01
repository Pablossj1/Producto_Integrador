"""
Problema 45: Dado un número, determinar cuántos dígitos tiene (Mientras).
"""

def main():
    n = int(input("Numero: "))
    c = 0
    while n > 0:
        n //= 10
        c += 1
    print(f"\nCant. Digitos: {c}")

if __name__ == "__main__":
    main()
