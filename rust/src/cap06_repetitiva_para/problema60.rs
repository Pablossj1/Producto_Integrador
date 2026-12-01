//! Problema 60: Obtener la suma de pares e impares de los primeros N números enteros positivos (Para).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let mut si = 0;
    let mut i = 1;
    while i <= n {
        si += i;
        i += 2;
    }
    let mut sp = 0;
    let mut i = 2;
    while i <= n {
        sp += i;
        i += 2;
    }
    println!("\nSuma pares: {}", sp);
    println!("Suma impares: {}", si);
}
