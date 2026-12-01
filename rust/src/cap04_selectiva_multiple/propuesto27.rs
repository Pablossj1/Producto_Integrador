//! Propuesto 27: Obtenga el nombre del estado civil según código: 0=Soltero, 1=Casado, 2=Divorciado, 3=Viudo.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let codigo: i32 = read_line("Codigo de estado civil (0-3): ").parse().unwrap_or(-1);
    let estado = match codigo {
        0 => "Soltero",
        1 => "Casado",
        2 => "Divorciado",
        3 => "Viudo",
        _ => "Codigo invalido",
    };
    println!("\nEstado civil: {}", estado);
}
