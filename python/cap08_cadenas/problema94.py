"""
Problema 94: Dada una frase, devolver la frase sin espacio en blancos.
"""

def main():
    f1 = input("Frase: ")
    f2 = f1.replace(" ", "")
    print()
    print(f"Frase sin espacios: {f2}")

if __name__ == '__main__':
    main()
