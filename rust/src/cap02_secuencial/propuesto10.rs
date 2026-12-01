//! Propuesto 10: Convertir grados sexagesimales a centesimales

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let s: f64 = read_line("Ingrese los grados sexagesimales: ").parse().unwrap_or(0.0);
    let c = s * 10.0 / 9.0;
    println!("Grados centesimales: {:.4}", c);
}
