"""
Problema 91: Se desea obtener los N primeros caracteres de un nombre.
"""

def main():
    n = input("Nombre: ")
    c = int(input("Cantidad: "))
    r = n[:c]
    print()
    print(f"Respuesta: {r}")

if __name__ == '__main__':
    main()
