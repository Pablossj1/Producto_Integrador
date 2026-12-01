//! Propuesto 24: Dado el número de un canal de televisión, determine cuál es el nombre del canal.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let canal: i32 = read_line("Numero de canal (2, 4, 5, 7, 9, 13): ").parse().unwrap_or(0);
    let nombre = match canal {
        2 => "Latina",
        4 => "America TV",
        5 => "Panamericana",
        7 => "TV Peru",
        9 => "ATV",
        13 => "Global TV",
        _ => "Canal desconocido",
    };
    println!("\nCanal: {}", nombre);
}
