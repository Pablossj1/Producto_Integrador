//! Problema 21: Al ingresar el valor de una temperatura, obtener el tipo de clima.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let t: i32 = read_line("Temperatura: ").parse().unwrap_or(0);
    let c = if t < 10 {
        "FRIO"
    } else if t <= 20 {
        "NUBLADO"
    } else if t <= 30 {
        "CALOR"
    } else {
        "TROPICAL"
    };
    println!("\nClima: {}", c);
}
