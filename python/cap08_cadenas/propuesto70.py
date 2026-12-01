"""
Propuesto 70: Desencriptar una frase restando 2 posiciones ASCII
"""

def main():
    frase = input("Ingrese la frase encriptada: ")
    desencriptada = "".join(chr(ord(c) - 2) for c in frase)
    print(f"Frase desencriptada: {desencriptada}")


if __name__ == '__main__':
    main()
