"""
Propuesto 54: Ordene 5 números en un vector según la forma que se indique: 'A' (ascendente) o 'D' (descendente).
"""

def main():
    v = [0] * 5
    for i in range(5):
        v[i] = int(input(f"Numero {i + 1}: "))
    forma = input("Forma de ordenamiento ('A' ascendente / 'D' descendente): ").strip().upper()
    for i in range(4):
        for j in range(4 - i):
            if (forma == 'A' and v[j] > v[j + 1]) or (forma == 'D' and v[j] < v[j + 1]):
                v[j], v[j + 1] = v[j + 1], v[j]
    print("\nVector ordenado:", v)


if __name__ == '__main__':
    main()
