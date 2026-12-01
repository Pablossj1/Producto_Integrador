//! Propuesto 23: Dados los operadores aritméticos (+, -, * y /), devuelva el nombre del operador (Suma, Resta, Multiplicación, División).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let op = read_line("Operador (+, -, *, /): ");
    let nombre = match op.as_str() {
        "+" => "Suma",
        "-" => "Resta",
        "*" => "Multiplicacion",
        "/" => "Division",
        _ => "Operador invalido",
    };
    println!("\nNombre del operador: {}", nombre);
}
