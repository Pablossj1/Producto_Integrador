"""
Propuesto 28: Determinar el monto por utilidades según tiempo de servicio y cargo.
"""

def main():
    anios = int(input("Anios de servicio: "))
    cargo = input("Cargo (A=Administrador, C=Contador, E=Empleado): ").strip().upper()

    monto = 0
    if cargo == "A":
        if anios <= 2:
            monto = 2000
        elif anios <= 5:
            monto = 2500
        elif anios <= 8:
            monto = 3000
        else:
            monto = 4000
    elif cargo == "C":
        if anios <= 2:
            monto = 1500
        elif anios <= 5:
            monto = 2000
        elif anios <= 8:
            monto = 2500
        else:
            monto = 3500
    elif cargo == "E":
        if anios <= 2:
            monto = 1000
        elif anios <= 5:
            monto = 1500
        elif anios <= 8:
            monto = 2000
        else:
            monto = 1500

    print(f"\nMonto de utilidades: {monto}")

if __name__ == '__main__':
    main()
