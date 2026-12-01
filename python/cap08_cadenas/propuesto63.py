"""
Propuesto 63: Reemplazar espacios en blanco por asteriscos
"""

def main():
    frase = input("Ingrese una frase: ")
    resultado = frase.replace(" ", "*")
    print(f"Resultado: {resultado}")


if __name__ == '__main__':
    main()
