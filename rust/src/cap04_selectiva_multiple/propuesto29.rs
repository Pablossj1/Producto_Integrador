//! Propuesto 29: Obtener ciudad que visitará según sexo y puntaje.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let sexo = read_line("Sexo (M=Masculino, F=Femenino): ").to_uppercase();
    let puntaje: i32 = read_line("Puntaje: ").parse().unwrap_or(0);

    let ciudad = match sexo.as_str() {
        "M" => match puntaje {
            18..=35 => "Arequipa",
            36..=75 => "Cuzco",
            p if p > 75 => "Iquitos",
            _ => "No aplica",
        },
        "F" => match puntaje {
            18..=35 => "Cuzco",
            36..=75 => "Iquitos",
            p if p > 75 => "Arequipa",
            _ => "No aplica",
        },
        _ => "No aplica",
    };

    println!("\nCiudad a visitar: {}", ciudad);
}
