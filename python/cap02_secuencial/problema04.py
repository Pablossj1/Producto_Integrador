"""
Problema 4: Hallar la potencia de a^n, donde «a» y «n» pertenecen a Z+.
"""

def main():
    a = int(input("a: "))
    n = int(input("n: "))
    p = a ** n
    print(f"\nPotencia: {p}")

if __name__ == "__main__":
    main()
