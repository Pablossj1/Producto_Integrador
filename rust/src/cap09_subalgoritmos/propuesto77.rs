//! Propuesto 77: Descuento o recargo según tipo de cliente y forma de pago usando funciones

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn descuento(tipo: char) -> f64 {
    match tipo {
        'G' => 0.15,
        'A' => 0.20,
        _ => 0.0,
    }
}

fn recargo(tipo: char) -> f64 {
    match tipo {
        'G' => 0.10,
        'A' => 0.05,
        _ => 0.0,
    }
}

pub fn main() {
    let monto: f64 = read_line("Ingrese el monto de compra: ").parse().unwrap_or(0.0);
    let tipo = read_line("Tipo de cliente (G: General, A: Afiliado): ")
        .to_uppercase()
        .chars()
        .next()
        .unwrap_or('G');
    let forma = read_line("Forma de pago (C: Contado, P: Plazos): ")
        .to_uppercase()
        .chars()
        .next()
        .unwrap_or('C');

    if forma == 'C' {
        let ajuste = monto * descuento(tipo);
        let total = monto - ajuste;
        println!("Descuento aplicado: {:.2}", ajuste);
        println!("Total a pagar: {:.2}", total);
    } else if forma == 'P' {
        let ajuste = monto * recargo(tipo);
        let total = monto + ajuste;
        println!("Recargo aplicado: {:.2}", ajuste);
        println!("Total a pagar: {:.2}", total);
    } else {
        println!("Forma de pago inválida.");
    }
}
