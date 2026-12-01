"""
Propuesto 71: Área y perímetro de un cuadrado usando un procedimiento
"""

def cuadrado(lado, salida):
    salida["area"] = lado * lado
    salida["perimetro"] = 4 * lado


def main():
    lado = float(input("Ingrese el lado del cuadrado: "))
    salida = {"area": 0.0, "perimetro": 0.0}
    cuadrado(lado, salida)
    print(f"Área: {salida['area']:.2f}")
    print(f"Perímetro: {salida['perimetro']:.2f}")


if __name__ == '__main__':
    main()
