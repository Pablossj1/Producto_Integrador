"""
Problema 93: Determine cuántas veces se repite una letra en una frase dada.
"""

def main():
    f = input("Frase: ")
    l = input("Letra: ")
    target = l[0].upper() if l else ""
    c = 0
    for ch in f:
        if ch.upper() == target:
            c += 1
    print()
    print(f"Cantidad: {c}")

if __name__ == '__main__':
    main()
