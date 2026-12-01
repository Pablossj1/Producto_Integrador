// Propuesto 28: Determinar el monto por utilidades según tiempo de servicio y cargo.
Algoritmo Propuesto28
    Definir anios, monto Como Entero
    Definir cargo Como Cadena
    Escribir "Anios de servicio: "
    Leer anios
    Escribir "Cargo (A=Administrador, C=Contador, E=Empleado): "
    Leer cargo
    monto <- 0
    Segun Mayusculas(cargo) Hacer
        "A":
            Si anios <= 2 Entonces
                monto <- 2000
            SiNo
                Si anios <= 5 Entonces
                    monto <- 2500
                SiNo
                    Si anios <= 8 Entonces
                        monto <- 3000
                    SiNo
                        monto <- 4000
                    FinSi
                FinSi
            FinSi
        "C":
            Si anios <= 2 Entonces
                monto <- 1500
            SiNo
                Si anios <= 5 Entonces
                    monto <- 2000
                SiNo
                    Si anios <= 8 Entonces
                        monto <- 2500
                    SiNo
                        monto <- 3500
                    FinSi
                FinSi
            FinSi
        "E":
            Si anios <= 2 Entonces
                monto <- 1000
            SiNo
                Si anios <= 5 Entonces
                    monto <- 1500
                SiNo
                    Si anios <= 8 Entonces
                        monto <- 2000
                    SiNo
                        monto <- 1500
                    FinSi
                FinSi
            FinSi
    FinSegun
    Escribir "Monto de utilidades: ", monto
FinAlgoritmo
