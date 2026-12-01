"""
Propuesto 47: Calcule la suma de la serie: s = 1/0! + x/1! + x^2/2! + ... + x^n/n! (ingresar x y n).
"""

def main():
    x = float(input("Ingrese x: "))
    n = int(input("Ingrese n: "))
    s = 1.0
    pot = 1.0
    fact = 1.0
    for i in range(1, n + 1):
        pot *= x
        fact *= i
        s += pot / fact
    print(f"\nSuma de la serie (s): {s:.6f}")


if __name__ == '__main__':
    main()
