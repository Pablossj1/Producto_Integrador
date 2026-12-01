//! Problema 22: Descuento o recargo según tipo de cliente (G/A) y forma de pago (C/P).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    const DESC_G: f32 = 0.15;
    const DESC_A: f32 = 0.2;
    const REC_G: f32 = 0.1;
    const REC_A: f32 = 0.05;

    let mc: f32 = read_line("Monto de compra: ").parse().unwrap_or(0.0);
    let tc = read_line("Tipo de cliente: ").chars().next().unwrap_or('G').to_ascii_uppercase();
    let fp = read_line("Forma de pago: ").chars().next().unwrap_or('C').to_ascii_uppercase();

    let (m, tp, r) = if tc == 'G' {
        if fp == 'C' {
            let m = mc * DESC_G;
            (m, mc - m, "DESCUENTO 15%")
        } else {
            let m = mc * REC_G;
            (m, mc + m, "RECARGO 10%")
        }
    } else {
        if fp == 'C' {
            let m = mc * DESC_A;
            (m, mc - m, "DESCUENTO 20%")
        } else {
            let m = mc * REC_A;
            (m, mc + m, "RECARGO 5%")
        }
    };

    println!("\n{}: {}", r, m);
    println!("Total a pagar: {}", tp);
}
