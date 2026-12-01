"""
Problema 49: Dado un número, devuelva el inverso del número (Mientras).
"""

def main():
    n = int(input("Numero: "))
    i = 0
    while n > 0:
        d = n % 10
        n //= 10
        i = i * 10 + d
    print(f"\nInverso: {i}")

if __name__ == "__main__":
    main()
