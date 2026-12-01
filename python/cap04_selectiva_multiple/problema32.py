"""
Problema 32: Al ingresar el día y el número de un mes, devolver la estación del año.
"""

def main():
    d = int(input("Dia: "))
    m = int(input("Mes: "))
    e = ""
    if m in [1, 2, 3]:
        e = "VERANO"
        if m == 3 and d > 20:
            e = "OTOÑO"
    elif m in [4, 5, 6]:
        e = "OTOÑO"
        if m == 6 and d > 21:
            e = "INVIERNO"
    elif m in [7, 8, 9]:
        e = "INVIERNO"
        if m == 9 and d > 22:
            e = "PRIMAVERA"
    elif m in [10, 11, 12]:
        e = "PRIMAVERA"
        if m == 12 and d > 20:
            e = "VERANO"
    print(f"\nEstacion: {e}")

if __name__ == "__main__":
    main()
