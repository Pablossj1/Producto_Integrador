"""
Problema 39: Dada una fecha válida, halle la fecha del siguiente día.
"""

def main():
    d = int(input("Dia: "))
    m = int(input("Mes: "))
    a = int(input("Año: "))

    if m in [1, 3, 5, 7, 8, 10, 12]:
        dmax = 31
    elif m in [4, 6, 9, 11]:
        dmax = 30
    elif m == 2:
        if a % 4 == 0 and (a % 100 != 0 or a % 400 == 0):
            dmax = 29
        else:
            dmax = 28
    else:
        dmax = 30

    d += 1
    if d > dmax:
        d = 1
        m += 1
        if m == 13:
            m = 1
            a += 1

    print(f"\nDia: {d}")
    print(f"Mes: {m}")
    print(f"Año: {a}")

if __name__ == "__main__":
    main()
