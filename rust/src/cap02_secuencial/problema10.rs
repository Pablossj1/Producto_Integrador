//! Problema 10: Crear un programa que permita convertir una cantidad de segundos en horas, minutos y segundos.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    const HORA: i32 = 3600;
    const MINUTO: i32 = 60;
    let mut t: i32 = read_line("Tiempo en segundos: ").parse().unwrap_or(0);
    let h = t / HORA;
    t %= HORA;
    let m = t / MINUTO;
    let s = t % MINUTO;
    println!("\nHora: {}", h);
    println!("Minuto: {}", m);
    println!("Segundo: {}", s);
}
