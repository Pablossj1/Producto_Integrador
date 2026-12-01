"""
Propuesto 21: Dado el número de un mes (1-12), devolver el mes en letras.
"""

def main():
    mes = int(input("Numero de mes (1-12): "))
    meses = {
        1: "Enero", 2: "Febrero", 3: "Marzo", 4: "Abril",
        5: "Mayo", 6: "Junio", 7: "Julio", 8: "Agosto",
        9: "Septiembre", 10: "Octubre", 11: "Noviembre", 12: "Diciembre"
    }
    nombre = meses.get(mes, "Mes invalido")
    print(f"\nMes: {nombre}")

if __name__ == '__main__':
    main()
