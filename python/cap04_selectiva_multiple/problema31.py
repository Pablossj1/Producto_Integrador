"""
Problema 31: Dada la nota promedio de un alumno, obtener la categoría.
"""

def main():
    p = int(input("Promedio: "))
    if 0 <= p <= 5:
        c = "PESIMO"
    elif 6 <= p <= 10:
        c = "MALO"
    elif 11 <= p <= 14:
        c = "REGULAR"
    elif 15 <= p <= 17:
        c = "BUENO"
    elif 18 <= p <= 20:
        c = "EXCELENTE"
    else:
        c = ""
    print(f"\nCategoria: {c}")

if __name__ == "__main__":
    main()
