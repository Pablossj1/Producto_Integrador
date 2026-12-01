"""
Problema 52: Determine si un número es capicúa o no (Mientras).
"""

def main():
    n = int(input("Numero: "))
    t = n
    i = 0
    while t > 0:
        d = t % 10
        t //= 10
        i = i * 10 + d

    if n == i:
        r = "ES CAPICUA"
    else:
        r = "NO ES CAPICUA"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
