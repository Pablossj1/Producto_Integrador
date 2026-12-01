//! Propuesto 25: Política de descuento al sueldo según Tipo de Tarjeta y Sexo. Calcular monto de descuento y sueldo neto.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let tipo = read_line("Tipo de tarjeta (O=Obrero, E=Empleado): ").to_uppercase();
    let sexo = read_line("Sexo (H=Hombre, M=Mujer): ").to_uppercase();
    let sueldo: f64 = read_line("Sueldo: ").parse().unwrap_or(0.0);

    let porcentaje = match (tipo.as_str(), sexo.as_str()) {
        ("O", "H") => 0.15,
        ("O", "M") => 0.10,
        ("E", "H") => 0.20,
        ("E", "M") => 0.15,
        _ => 0.0,
    };

    let descuento = sueldo * porcentaje;
    let sueldo_neto = sueldo - descuento;
    println!("\nDescuento: {:.2}", descuento);
    println!("Sueldo neto: {:.2}", sueldo_neto);
}
