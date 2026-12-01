"""
Problema 81: Busque un número dentro de una matriz de 4x3, determine la posición y si existe o no el número buscado, use el método de búsqueda secuencial.
"""

def main():
    n = [[0] * 3 for _ in range(4)]
    for i in range(4):
        for j in range(3):
            n[i][j] = int(input(f"Numero ({i},{j}): "))
    nb = int(input("Numero a buscar: "))
    r = "NO EXISTE"
    p1 = -1
    p2 = -1
    for i in range(4):
        for j in range(3):
            if n[i][j] == nb:
                r = "SI EXISTE"
                p1 = i
                p2 = j
                break
        if r == "SI EXISTE":
            break
    print()
    print(f"Respuesta: {r}")
    print(f"Posicion 1era Dim.: {p1}")
    print(f"Posicion 2da Dim.: {p2}")

if __name__ == '__main__':
    main()
