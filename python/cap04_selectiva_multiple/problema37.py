"""
Problema 37: Calificar lanzamiento de tres dados según cantidad de seis obtenidos.
"""

def main():
    d1 = int(input("Dado 1: "))
    d2 = int(input("Dado 2: "))
    d3 = int(input("Dado 3: "))
    if d1 == 6 and d2 == 6 and d3 == 6:
        p = "ORO"
    elif (d1 == 6 and d2 == 6) or (d1 == 6 and d3 == 6) or (d2 == 6 and d3 == 6):
        p = "PLATA"
    elif d1 == 6 or d2 == 6 or d3 == 6:
        p = "BRONCE"
    else:
        p = "PERDIO"
    print(f"\nPremio: {p}")

if __name__ == "__main__":
    main()
