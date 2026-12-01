"""
Propuesto 11: Determinar si una persona es mayor o menor de edad
"""

def main():
    edad = int(input("Ingrese la edad de la persona: "))
    if edad >= 18:
        print("Es mayor de edad.")
    else:
        print("Es menor de edad.")


if __name__ == '__main__':
    main()
