//! Problema 34: Importe de examen de admisión según colegio (N/P) y nivel (A/B/C).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let c = read_line("Colegio: ").chars().next().unwrap_or('N').to_ascii_uppercase();
    let n = read_line("Nivel: ").chars().next().unwrap_or('A').to_ascii_uppercase();
    let mp = match (c, n) {
        ('N', 'A') => 300,
        ('N', 'B') => 200,
        ('N', 'C') => 100,
        ('P', 'A') => 400,
        ('P', 'B') => 300,
        ('P', 'C') => 200,
        _ => 0,
    };
    println!("\nMonto a pagar: {}", mp);
}
