"""
Propuesto 65: Determinar si una palabra existe en una frase
"""

def main():
    frase = input("Ingrese una frase: ")
    palabra = input("Ingrese la palabra a buscar: ").strip()
    palabras = frase.lower().split()
    if palabra.lower() in palabras:
        print(f"La palabra '{palabra}' SÍ existe en la frase.")
    else:
        print(f"La palabra '{palabra}' NO existe en la frase.")


if __name__ == '__main__':
    main()
