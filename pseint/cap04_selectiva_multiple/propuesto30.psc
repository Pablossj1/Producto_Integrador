// Propuesto 30: Dada una fecha (día, mes, año), determine cuántos días faltan para que acabe el año (considere año bisiesto).
Algoritmo Propuesto30
    Definir dia, mes, anio, feb, transcurridos, total_anio, faltan, dias_actual Como Entero
    Definir bisiesto Como Logico
    Escribir "Dia: "
    Leer dia
    Escribir "Mes (1-12): "
    Leer mes
    Escribir "Anio: "
    Leer anio
    bisiesto <- (anio MOD 4 = 0 Y anio MOD 100 <> 0) O (anio MOD 400 = 0)
    Si bisiesto Entonces
        feb <- 29
        total_anio <- 366
    SiNo
        feb <- 28
        total_anio <- 365
    FinSi
    transcurridos <- 0
    dias_actual <- 0
    Segun mes Hacer
        1: transcurridos <- 0; dias_actual <- 31
        2: transcurridos <- 31; dias_actual <- feb
        3: transcurridos <- 31 + feb; dias_actual <- 31
        4: transcurridos <- 62 + feb; dias_actual <- 30
        5: transcurridos <- 92 + feb; dias_actual <- 31
        6: transcurridos <- 123 + feb; dias_actual <- 30
        7: transcurridos <- 153 + feb; dias_actual <- 31
        8: transcurridos <- 184 + feb; dias_actual <- 31
        9: transcurridos <- 215 + feb; dias_actual <- 30
        10: transcurridos <- 245 + feb; dias_actual <- 31
        11: transcurridos <- 276 + feb; dias_actual <- 30
        12: transcurridos <- 306 + feb; dias_actual <- 31
    FinSegun
    Si mes >= 1 Y mes <= 12 Y dia >= 1 Y dia <= dias_actual Entonces
        faltan <- total_anio - (transcurridos + dia)
        Escribir "Dias que faltan para acabar el anio: ", faltan
    SiNo
        Escribir "Fecha invalida"
    FinSi
FinAlgoritmo
