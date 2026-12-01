//! Problema 44: Obtener la cantidad de los primeros N números múltiplos de 5 (Mientras).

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
    let mut c = 0;
    let mut i = 1;
    while i <= n {
        if i % 5 == 0 {
            c += 1;
        }
        i += 1;
    }
    println!("\nCantidad: {}", c);
}
