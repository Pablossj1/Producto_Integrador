"""
Problema 5: Hallar la radicación de la raíz n-ésima de a, donde a y n pertenecen a Z+.
"""

def main():
    a = float(input("a: "))
    n = float(input("n: "))
    r = a ** (1.0 / n)
    print(f"\nRadicacion: {r:.2f}")

if __name__ == "__main__":
    main()
