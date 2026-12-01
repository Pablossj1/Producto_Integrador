//! Propuesto 50: Obtenga la cantidad de los números capicúas de n cifras.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: u32 = read_line("Cantidad de cifras (n): ").parse().unwrap_or(0);
    let mut cantidad: i64 = 0;
    if n >= 1 {
        let inicio: i64 = 10_i64.pow(n - 1);
        let fin: i64 = 10_i64.pow(n) - 1;
        for num in inicio..=fin {
            let mut temp = num;
            let mut inv = 0;
            while temp > 0 {
                inv = inv * 10 + (temp % 10);
                temp /= 10;
            }
            if inv == num {
                cantidad += 1;
            }
        }
    }
    println!("\nCantidad de numeros capicuas de {} cifras: {}", n, cantidad);
}
