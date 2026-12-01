"""
Problema 87: Ingrese su nombre y apellido, y obtenga esa información en mayúscula y separada por una coma: XXXXX, XXXXX.
"""

def main():
    nom = input("Nombre: ")
    ape = input("Apellido: ")
    nomape = (nom + ", " + ape).upper()
    print()
    print(f"Nombre y Apellido: {nomape}")

if __name__ == '__main__':
    main()
