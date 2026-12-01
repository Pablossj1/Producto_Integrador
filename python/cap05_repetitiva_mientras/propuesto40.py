"""
Propuesto 40: Dados 2 números, obtener el MCD (máximo común divisor) usando el método de factorización simultánea.
"""

def main():
    a = int(input("Primer numero: "))
    b = int(input("Segundo numero: "))
    x = abs(a)
    y = abs(b)

    if x == 0:
        mcd = y
    elif y == 0:
        mcd = x
    else:
        mcd = 1
        d = 2
        while d <= x and d <= y:
            if x % d == 0 and y % d == 0:
                mcd *= d
                x //= d
                y //= d
            else:
                d += 1

    print(f"\nMCD (Factorizacion simultanea): {mcd}")

if __name__ == '__main__':
    main()
