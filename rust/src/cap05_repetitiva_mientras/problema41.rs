//! Problema 41: Obtener la suma de los primeros N números naturales positivos (Mientras).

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
    let mut i = 1;
    let mut s = 0;
    while i <= n {
        s += i;
        i += 1;
    }
    println!("\nSuma: {}", s);
}
