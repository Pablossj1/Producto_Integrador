"""
Propuesto 66: Determinar si una palabra es palíndromo
"""

def main():
    palabra = input("Ingrese una palabra: ").strip()
    limpia = palabra.lower()
    if limpia == limpia[::-1] and len(limpia) > 0:
        print(f"La palabra '{palabra}' ES palíndromo.")
    else:
        print(f"La palabra '{palabra}' NO es palíndromo.")


if __name__ == '__main__':
    main()
