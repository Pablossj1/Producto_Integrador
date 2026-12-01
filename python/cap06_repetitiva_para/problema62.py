"""
Problema 62: Indicar si un número es perfecto o no (Para).
"""

def main():
    n = int(input("Numero: "))
    s = 0
    for i in range(1, (n // 2) + 1):
        if n % i == 0:
            s += i

    if n == s:
        r = "PERFECTO"
    else:
        r = "NO ES PERFECTO"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
