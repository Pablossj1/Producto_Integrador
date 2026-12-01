"""
Problema 76: Lea 4 números y almacénelos en un vector llamado «A», y otros 4 números en un vector llamado «B», y determine cuántos números de «A» se encuentran en «B».
"""

def main():
    a = [0] * 4
    b = [0] * 4
    print("Arreglo A")
    print("==========")
    for i in range(4):
        a[i] = int(input(f"Numero {i + 1}: "))
    print()
    print("Arreglo B")
    print("==========")
    for i in range(4):
        b[i] = int(input(f"Numero {i + 1}: "))
    c = 0
    for i in range(4):
        for j in range(4):
            if a[i] == b[j]:
                c += 1
    print()
    print(f"Cantidad: {c}")

if __name__ == '__main__':
    main()
