"""
Propuesto 30: Dada una fecha (día, mes, año), determine cuántos días faltan para que acabe el año (considere año bisiesto).
"""

def main():
    dia = int(input("Dia: "))
    mes = int(input("Mes (1-12): "))
    anio = int(input("Anio: "))

    bisiesto = (anio % 4 == 0 and anio % 100 != 0) or (anio % 400 == 0)
    dias_mes = [31, 29 if bisiesto else 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31]

    if 1 <= mes <= 12 and 1 <= dia <= dias_mes[mes - 1]:
        transcurridos = sum(dias_mes[:mes - 1]) + dia
        total_anio = 366 if bisiesto else 365
        faltan = total_anio - transcurridos
        print(f"\nDias que faltan para acabar el anio: {faltan}")
    else:
        print("\nFecha invalida")

if __name__ == '__main__':
    main()
