"""
Problema 35: Dado el número de mes y año, determinar nombre de mes y cantidad de días.
"""

def main():
    m = int(input("Mes: "))
    a = int(input("Año: "))
    d = 0
    ml = ""
    if m in [1, 3, 5, 7, 8, 10, 12]:
        d = 31
    elif m in [4, 6, 9, 11]:
        d = 30
    elif m == 2:
        if a % 4 == 0 and (a % 100 != 0 or a % 400 == 0):
            d = 29
        else:
            d = 28

    nombres = {
        1: "ENERO", 2: "FEBRERO", 3: "MARZO", 4: "ABRIL", 5: "MAYO", 6: "JUNIO",
        7: "JULIO", 8: "AGOSTO", 9: "SEPTIEMBRE", 10: "OCTUBRE", 11: "NOVIEMBRE", 12: "DICIEMBRE"
    }
    ml = nombres.get(m, "")
    print(f"\nMes: {ml}")
    print(f"Dias: {d}")

if __name__ == "__main__":
    main()
