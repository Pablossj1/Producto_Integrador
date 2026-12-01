"""
Problema 75: Busque un número en 7 números ingresados; determine la posición y si existe o no el número buscado. Use el método de búsqueda secuencial.
"""

def main():
    n = [0] * 7
    for i in range(7):
        n[i] = int(input(f"Numero {i + 1}: "))
    nb = int(input("Numero a buscar: "))
    r = "NO EXISTE"
    p = -1
    for i in range(7):
        if n[i] == nb:
            r = "EXISTE"
            p = i
            break
    print()
    print(f"Respuesta: {r}")
    print(f"Posicion: {p}")

if __name__ == '__main__':
    main()
