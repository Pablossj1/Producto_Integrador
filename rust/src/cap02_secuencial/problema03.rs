//! Problema 3: Dado el valor de venta de un producto, hallar el IGV (19 %) y el precio de venta.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let vv: f64 = read_line("Valor de venta: ").parse().unwrap_or(0.0);
    let igv = vv * 0.19;
    let pv = vv + igv;
    println!("\nIGV: {:.2}", igv);
    println!("precio de venta: {:.2}", pv);
}
