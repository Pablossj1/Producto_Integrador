"""
Propuesto 29: Obtener ciudad que visitará según sexo y puntaje.
"""

def main():
    sexo = input("Sexo (M=Masculino, F=Femenino): ").strip().upper()
    puntaje = int(input("Puntaje: "))

    ciudad = "No aplica"
    if sexo == "M":
        if 18 <= puntaje <= 35:
            ciudad = "Arequipa"
        elif 36 <= puntaje <= 75:
            ciudad = "Cuzco"
        elif puntaje > 75:
            ciudad = "Iquitos"
    elif sexo == "F":
        if 18 <= puntaje <= 35:
            ciudad = "Cuzco"
        elif 36 <= puntaje <= 75:
            ciudad = "Iquitos"
        elif puntaje > 75:
            ciudad = "Arequipa"

    print(f"\nCiudad a visitar: {ciudad}")

if __name__ == '__main__':
    main()
