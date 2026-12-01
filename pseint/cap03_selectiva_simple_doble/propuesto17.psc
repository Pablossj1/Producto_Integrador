// Propuesto 17: Calcular saldo actual según movimiento de retiro o depósito
Algoritmo Propuesto17
    Definir saldoAnterior, monto, saldoActual Como Real
    Definir tipo Como Caracter
    Escribir "Ingrese el saldo anterior: "
    Leer saldoAnterior
    Escribir "Ingrese el tipo de movimiento ('R' retiro, 'D' depósito): "
    Leer tipo
    Escribir "Ingrese el monto de la transacción: "
    Leer monto
    Si Mayusculas(tipo) = "R" Entonces
        saldoActual <- saldoAnterior - monto
        Escribir "Saldo actual: ", saldoActual
    SiNo
        Si Mayusculas(tipo) = "D" Entonces
            saldoActual <- saldoAnterior + monto
            Escribir "Saldo actual: ", saldoActual
        SiNo
            Escribir "Tipo de movimiento no válido."
        FinSi
    FinSi
FinAlgoritmo
