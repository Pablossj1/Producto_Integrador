"""
Problema 30: Al ingresar el número de un mes, devolver la estación del año.
"""

def main():
    m = int(input("Mes: "))
    if m in [1, 2, 3]:
        e = "VERANO"
    elif m in [4, 5, 6]:
        e = "OTOÑO"
    elif m in [7, 8, 9]:
        e = "INVIERNO"
    elif m in [10, 11, 12]:
        e = "PRIMAVERA"
    else:
        e = ""
    print(f"\nEstacion: {e}")

if __name__ == "__main__":
    main()
