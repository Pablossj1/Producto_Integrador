"""
Propuesto 22: Lea un número del 1 al 7 y devuelva el día de la semana, considere que 1 es Domingo.
"""

def main():
    dia = int(input("Numero de dia (1-7): "))
    dias = {
        1: "Domingo", 2: "Lunes", 3: "Martes", 4: "Miercoles",
        5: "Jueves", 6: "Viernes", 7: "Sabado"
    }
    nombre = dias.get(dia, "Dia invalido")
    print(f"\nDia: {nombre}")

if __name__ == '__main__':
    main()
