"""
Propuesto 64: Determinar si una letra está en minúscula o mayúscula
"""

def main():
    entrada = input("Ingrese una letra: ")
    if not entrada:
        print("No se ingresó ningún carácter.")
        return
    letra = entrada[0]
    if letra.isupper():
        print(f"La letra '{letra}' está en MAYÚSCULA.")
    elif letra.islower():
        print(f"La letra '{letra}' está en minúscula.")
    else:
        print(f"El carácter '{letra}' no es una letra.")


if __name__ == '__main__':
    main()
