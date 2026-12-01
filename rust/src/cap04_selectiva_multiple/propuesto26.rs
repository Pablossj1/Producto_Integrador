//! Propuesto 26: Una frutería ofrece manzanas con descuento según kilos. Ingresar kilos y precio por kilo, determinar cuánto pagará.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let kilos: f64 = read_line("Kilos de manzanas: ").parse().unwrap_or(0.0);
    let precio: f64 = read_line("Precio por kilo: ").parse().unwrap_or(0.0);

    let porcentaje = if kilos <= 2.0 {
        0.0
    } else if kilos <= 5.0 {
        0.10
    } else if kilos <= 10.0 {
        0.20
    } else {
        0.30
    };

    let subtotal = kilos * precio;
    let descuento = subtotal * porcentaje;
    let total = subtotal - descuento;
    println!("\nSubtotal: {:.2}", subtotal);
    println!("Descuento ({:.0}%): {:.2}", porcentaje * 100.0, descuento);
    println!("Total a pagar: {:.2}", total);
}
