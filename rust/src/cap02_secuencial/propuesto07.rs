//! Propuesto 7: Equivalente de horas en minutos y segundos

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let horas: f64 = read_line("Ingrese la cantidad de horas: ").parse().unwrap_or(0.0);
    let minutos = horas * 60.0;
    let segundos = horas * 3600.0;
    println!("Minutos: {:.2}", minutos);
    println!("Segundos: {:.2}", segundos);
}
