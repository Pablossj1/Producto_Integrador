"""
Problema 38: Dado día, mes y año, determine si es una fecha correcta (considerar bisiestos).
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
        dmax = 0

    if (d > 0 and d <= dmax) and (m > 0 and m < 13) and a > 0:
        r = "CORRECTO"
    else:
        r = "INCORRECTO"
    print(f"\nRespuesta: {r}")

if __name__ == "__main__":
    main()
