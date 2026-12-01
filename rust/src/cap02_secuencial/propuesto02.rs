//! Propuesto 2: Cantidad de números enteros incluidos entre dos enteros

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: i64 = read_line("Ingrese el primer número entero (a): ").parse().unwrap_or(0);
    let b: i64 = read_line("Ingrese el segundo número entero (b): ").parse().unwrap_or(0);
    let cantidad = if a != b { (b - a).abs() - 1 } else { 0 };
    println!("Cantidad de números enteros incluidos entre {} y {}: {}", a, b, cantidad);
}
