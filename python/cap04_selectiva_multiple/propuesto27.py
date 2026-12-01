"""
Propuesto 27: Obtenga el nombre del estado civil según código: 0=Soltero, 1=Casado, 2=Divorciado, 3=Viudo.
"""

def main():
    codigo = int(input("Codigo de estado civil (0-3): "))
    estados = {
        0: "Soltero",
        1: "Casado",
        2: "Divorciado",
        3: "Viudo"
    }
    estado = estados.get(codigo, "Codigo invalido")
    print(f"\nEstado civil: {estado}")

if __name__ == '__main__':
    main()
