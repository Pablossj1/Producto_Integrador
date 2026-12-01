//! Propuesto 3: Descomponer milímetros en metros, decímetros, centímetros y milímetros

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let total_mm: i64 = read_line("Ingrese la cantidad de milímetros: ").parse().unwrap_or(0);
    let metros = total_mm / 1000;
    let resto = total_mm % 1000;
    let decimetros = resto / 100;
    let resto = resto % 100;
    let centimetros = resto / 10;
    let milimetros = resto % 10;
    println!("Metros: {}", metros);
    println!("Decímetros: {}", decimetros);
    println!("Centímetros: {}", centimetros);
    println!("Milímetros: {}", milimetros);
}
