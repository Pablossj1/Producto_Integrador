//! Propuesto 17: Calcular saldo actual según movimiento de retiro o depósito

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let saldo_anterior: f64 = read_line("Ingrese el saldo anterior: ").parse().unwrap_or(0.0);
    let tipo = read_line("Ingrese el tipo de movimiento ('R' retiro, 'D' depósito): ").to_uppercase();
    let monto: f64 = read_line("Ingrese el monto de la transacción: ").parse().unwrap_or(0.0);
    if tipo == "R" {
        let saldo_actual = saldo_anterior - monto;
        println!("Saldo actual: {:.2}", saldo_actual);
    } else if tipo == "D" {
        let saldo_actual = saldo_anterior + monto;
        println!("Saldo actual: {:.2}", saldo_actual);
    } else {
        println!("Tipo de movimiento no válido.");
    }
}
