// Problema 10: Crear un programa que permita convertir una cantidad de segundos en horas, minutos y segundos.
Algoritmo Problema10
    Definir HORA, MINUTO, t, h, m, s Como Entero
    HORA <- 3600
    MINUTO <- 60
    Escribir "Tiempo en segundos: "
    Leer t
    h <- trunc(t / HORA)
    t <- t % HORA
    m <- trunc(t / MINUTO)
    s <- t % MINUTO
    Escribir ""
    Escribir "Hora: ", h
    Escribir "Minuto: ", m
    Escribir "Segundo: ", s
FinAlgoritmo
