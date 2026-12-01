//! Propuesto 11: Determinar si una persona es mayor o menor de edad

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let edad: i32 = read_line("Ingrese la edad de la persona: ").parse().unwrap_or(0);
    if edad >= 18 {
        println!("Es mayor de edad.");
    } else {
        println!("Es menor de edad.");
    }
}
