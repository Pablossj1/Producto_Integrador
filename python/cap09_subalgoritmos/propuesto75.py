"""
Propuesto 75: Clasificar un carácter usando un procedimiento
"""

def clasificar_caracter(c, salida):
    if c.lower() in "aeiouáéíóú":
        salida["tipo"] = "Vocal"
    elif c.isupper():
        salida["tipo"] = "Letra mayúscula"
    elif c.islower():
        salida["tipo"] = "Letra minúscula"
    elif c.isdigit():
        salida["tipo"] = "Número"
    else:
        salida["tipo"] = "Símbolo"


def main():
    entrada = input("Ingrese un carácter: ")
    if not entrada:
        print("No se ingresó ningún carácter.")
        return
    salida = {"tipo": ""}
    clasificar_caracter(entrada[0], salida)
    print(f"El carácter '{entrada[0]}' es: {salida['tipo']}")


if __name__ == '__main__':
    main()
