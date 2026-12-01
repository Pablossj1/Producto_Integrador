"""
Propuesto 73: Etapa de la vida según la edad usando un procedimiento
"""

def etapa(edad, salida):
    if edad < 0:
        salida["etapa"] = "Edad inválida"
    elif edad <= 2:
        salida["etapa"] = "Bebé"
    elif edad <= 5:
        salida["etapa"] = "Niño"
    elif edad <= 12:
        salida["etapa"] = "Puber"
    elif edad <= 18:
        salida["etapa"] = "Adolescente"
    elif edad <= 25:
        salida["etapa"] = "Joven"
    elif edad <= 60:
        salida["etapa"] = "Adulto"
    else:
        salida["etapa"] = "Anciano"


def main():
    edad = int(input("Ingrese la edad de la persona: "))
    salida = {"etapa": ""}
    etapa(edad, salida)
    print(f"Etapa de la vida: {salida['etapa']}")


if __name__ == '__main__':
    main()
