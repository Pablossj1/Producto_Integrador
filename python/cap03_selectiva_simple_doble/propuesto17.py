"""
Propuesto 17: Calcular saldo actual según movimiento de retiro o depósito
"""

def main():
    saldo_anterior = float(input("Ingrese el saldo anterior: "))
    tipo = input("Ingrese el tipo de movimiento ('R' retiro, 'D' depósito): ").strip().upper()
    monto = float(input("Ingrese el monto de la transacción: "))
    if tipo == 'R':
        saldo_actual = saldo_anterior - monto
        print(f"Saldo actual: {saldo_actual:.2f}")
    elif tipo == 'D':
        saldo_actual = saldo_anterior + monto
        print(f"Saldo actual: {saldo_actual:.2f}")
    else:
        print("Tipo de movimiento no válido.")


if __name__ == '__main__':
    main()
