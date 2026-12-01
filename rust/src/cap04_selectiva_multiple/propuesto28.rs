//! Propuesto 28: Determinar el monto por utilidades según tiempo de servicio y cargo.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let anios: i32 = read_line("Anios de servicio: ").parse().unwrap_or(0);
    let cargo = read_line("Cargo (A=Administrador, C=Contador, E=Empleado): ").to_uppercase();

    let monto = match cargo.as_str() {
        "A" => match anios {
            ..=2 => 2000,
            3..=5 => 2500,
            6..=8 => 3000,
            _ => 4000,
        },
        "C" => match anios {
            ..=2 => 1500,
            3..=5 => 2000,
            6..=8 => 2500,
            _ => 3500,
        },
        "E" => match anios {
            ..=2 => 1000,
            3..=5 => 1500,
            6..=8 => 2000,
            _ => 1500,
        },
        _ => 0,
    };

    println!("\nMonto de utilidades: {}", monto);
}
