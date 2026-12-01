"""
Problema 99: Dado un número, determinar cuántos dígitos tiene. Cree una función para resolver el problema.
"""

def cantidad_digitos(num):
    c = 0
    while num > 0:
        num = num // 10
        c += 1
    return c

def main():
    n = int(input("Numero: "))
    c = cantidad_digitos(n)
    print()
    print(f"Cant. Digitos: {c}")

if __name__ == '__main__':
    main()
