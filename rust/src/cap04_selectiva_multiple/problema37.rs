//! Problema 37: Calificar lanzamiento de tres dados según cantidad de seis obtenidos.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let d1: i32 = read_line("Dado 1: ").parse().unwrap_or(0);
    let d2: i32 = read_line("Dado 2: ").parse().unwrap_or(0);
    let d3: i32 = read_line("Dado 3: ").parse().unwrap_or(0);
    let p = if d1 == 6 && d2 == 6 && d3 == 6 {
        "ORO"
    } else if (d1 == 6 && d2 == 6) || (d1 == 6 && d3 == 6) || (d2 == 6 && d3 == 6) {
        "PLATA"
    } else if d1 == 6 || d2 == 6 || d3 == 6 {
        "BRONCE"
    } else {
        "PERDIO"
    };
    println!("\nPremio: {}", p);
}
