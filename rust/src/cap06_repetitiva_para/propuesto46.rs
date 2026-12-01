//! Propuesto 46: Dada la cantidad de cifras y un divisor, determine cuántos números múltiplos existen del divisor con dichas cifras.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let cifras: u32 = read_line("Cantidad de cifras: ").parse().unwrap_or(0);
    let divisor: i64 = read_line("Divisor: ").parse().unwrap_or(0);
    let mut cantidad: i64 = 0;
    if cifras >= 1 && divisor != 0 {
        let inicio: i64 = 10_i64.pow(cifras - 1);
        let fin: i64 = 10_i64.pow(cifras) - 1;
        for i in inicio..=fin {
            if i % divisor == 0 {
                cantidad += 1;
            }
        }
    }
    println!("\nCantidad de multiplos de {} con {} cifras: {}", divisor, cifras, cantidad);
}
