"""
Propuesto 61: Mensaje de bienvenida personalizado
"""

def main():
    nombre = input("Ingrese su nombre: ").strip()
    mensaje = f"Bienvenido: Sr(a) {nombre}, a su tienda de preferencia"
    print(mensaje)


if __name__ == '__main__':
    main()
