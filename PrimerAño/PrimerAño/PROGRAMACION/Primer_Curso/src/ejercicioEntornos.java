
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author dmaic
 */

public class ejercicioEntornos {

    public static void main(String[] args) {
        binario();
    }
    
    public static void binario() {
        Scanner scanner = new Scanner(System.in);
        // Pedimos al usuario que ingrese un número
        System.out.println("Ingrese un numero en el sistema decimal positivo:");
        int numero = scanner.nextInt();
        
        // Variable para almacenar el resultado binario
        String binario = "";
        
        if (numero > 0) { // Si el número es mayor que cero
            while (numero > 0) {
                // Colocar breakpoint en la siguiente línea - PUNTO 1
                if (numero % 2 == 0) {
                    binario = "0" + binario;
                } else {
                    binario = "1" + binario;
                }
                // Colocar breakpoint en la siguiente línea - PUNTO DE DIVISIÓN
                numero = numero / 2;
                
                // Para ayudar en la depuración, agregamos un print
                System.out.println("Valor actual de numero: " + numero);
                System.out.println("Valor actual de binario: " + binario);
            }
        } else if (numero == 0) {
            binario = "0";
        } else {
            binario = "No se pudo convertir el número. Ingrese solo números positivos";
        }
        
        System.out.println("El numero convertido a binario es: " + binario);
        scanner.close();
    }
}