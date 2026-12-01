"""
Problema 51: Obtenga el cociente y el residuo de una división mediante restas sucesivas (Mientras).
"""

def main():
    n = int(input("Numerador: "))
    d = int(input("Denominador: "))
    c = 0
    while n >= d:
        n -= d
        c += 1
    r = n
    print(f"\nCociente: {c}")
    print(f"Residuo: {r}")

if __name__ == "__main__":
    main()
