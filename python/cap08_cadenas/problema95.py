"""
Problema 95: Dada una frase, devuelva los espacios en blanco de la frase con *.
"""

def main():
    f1 = input("Frase: ")
    f2 = f1.replace(" ", "*")
    print()
    print(f"Frase encriptada: {f2}")

if __name__ == '__main__':
    main()
