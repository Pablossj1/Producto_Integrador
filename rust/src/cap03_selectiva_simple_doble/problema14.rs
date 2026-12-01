//! Problema 14: Determinar si un número es múltiplo de 3 y 5.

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
    let r = if n % 3 == 0 && n % 5 == 0 {
        "SI ES MULTIPLO DE 3 Y 5"
    } else {
        "NO ES MULTIPLO DE 3 Y 5"
    };
    println!("\nResultado: {}", r);
}
