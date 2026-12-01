//! Propuesto 73: Etapa de la vida según la edad usando un procedimiento

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn etapa(edad: i32, etapa_vida: &mut String) {
    let texto = if edad < 0 {
        "Edad inválida"
    } else if edad <= 2 {
        "Bebé"
    } else if edad <= 5 {
        "Niño"
    } else if edad <= 12 {
        "Puber"
    } else if edad <= 18 {
        "Adolescente"
    } else if edad <= 25 {
        "Joven"
    } else if edad <= 60 {
        "Adulto"
    } else {
        "Anciano"
    };
    *etapa_vida = texto.to_string();
}

pub fn main() {
    let edad: i32 = read_line("Ingrese la edad de la persona: ").parse().unwrap_or(0);
    let mut etapa_vida = String::new();
    etapa(edad, &mut etapa_vida);
    println!("Etapa de la vida: {}", etapa_vida);
}
