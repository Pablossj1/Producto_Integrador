//! Propuesto 49: Obtenga la cantidad de los números primos de n cifras.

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
            if num >= 2 {
                let mut es_primo = true;
                let mut d: i64 = 2;
                while d * d <= num {
                    if num % d == 0 {
                        es_primo = false;
                        break;
                    }
                    d += 1;
                }
                if es_primo {
                    cantidad += 1;
                }
            }
        }
    }
    println!("\nCantidad de numeros primos de {} cifras: {}", n, cantidad);
}
