"""
Propuesto 16: Promedio de las tres mejores notas de cuatro y condición de aprobación
"""

def main():
    n1 = float(input("Ingrese la nota 1: "))
    n2 = float(input("Ingrese la nota 2: "))
    n3 = float(input("Ingrese la nota 3: "))
    n4 = float(input("Ingrese la nota 4: "))
    menor = n1
    if n2 < menor:
        menor = n2
    if n3 < menor:
        menor = n3
    if n4 < menor:
        menor = n4
    promedio = (n1 + n2 + n3 + n4 - menor) / 3.0
    print(f"Promedio de las 3 mejores notas: {promedio:.2f}")
    if promedio >= 11:
        print("Aprobado")
    else:
        print("Desaprobado")


if __name__ == '__main__':
    main()
