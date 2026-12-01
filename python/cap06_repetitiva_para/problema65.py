"""
Problema 65: Dado un rango numérico entero, obtener cantidad de positivos y negativos que existen en el rango.
"""

def main():
    ni = int(input("Num. Inicial: "))
    nf = int(input("Num. Final: "))
    cp = 0
    cn = 0
    for i in range(ni, nf + 1):
        if i != 0:
            if i < 0:
                cn += 1
            else:
                cp += 1
    print(f"\nCant. Positivo: {cp}")
    print(f"Cant. Negativo: {cn}")

if __name__ == "__main__":
    main()
