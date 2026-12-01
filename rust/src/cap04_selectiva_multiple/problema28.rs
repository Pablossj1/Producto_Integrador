//! Problema 28: Dados dos números enteros y un operador (+, -, * y /), devolver la operación de los dos números.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let op_str = read_line("Operacion: ");
    let op = op_str.chars().next().unwrap_or('+');
    let n1: i32 = read_line("Numero 1: ").parse().unwrap_or(0);
    let n2: i32 = read_line("Numero 2: ").parse().unwrap_or(0);
    let r = match op {
        '+' => n1 + n2,
        '-' => n1 - n2,
        '*' => n1 * n2,
        '/' => if n2 != 0 { n1 / n2 } else { 0 },
        _ => 0,
    };
    println!("\nResultado: {}", r);
}
