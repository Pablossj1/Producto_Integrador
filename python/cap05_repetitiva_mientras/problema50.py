"""
Problema 50: Indicar si un número es cubo perfecto (Armstrong) o no (Mientras).
"""

def main():
    n = int(input("Numero: "))
    t = n
    s = 0
    while t > 0:
        d = t % 10
        t //= 10
        s += d ** 3

    if n == s:
        r = "CUBO PERFECTO"
    else:
        r = "NO ES CUBO PERFECTO"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
