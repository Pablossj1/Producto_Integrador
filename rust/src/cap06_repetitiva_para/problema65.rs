//! Problema 65: Dado un rango numérico entero, obtener cantidad de positivos y negativos que existen en el rango.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let ni: i32 = read_line("Num. Inicial: ").parse().unwrap_or(0);
    let nf: i32 = read_line("Num. Final: ").parse().unwrap_or(0);
    let mut cp = 0;
    let mut cn = 0;
    for i in ni..=nf {
        if i != 0 {
            if i < 0 {
                cn += 1;
            } else {
                cp += 1;
            }
        }
    }
    println!("\nCant. Positivo: {}", cp);
    println!("Cant. Negativo: {}", cn);
}
