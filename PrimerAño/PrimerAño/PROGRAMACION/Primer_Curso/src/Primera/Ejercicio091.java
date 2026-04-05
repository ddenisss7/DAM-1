/*
Factorial con recursividad
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio091 {
    public static void main(String args[]){
        int numero = 5; 
        int resultado = factorial(numero);
        System.out.println("El factorial de " + numero + " es " + resultado);
    }
    
    
    public static int factorial(int n){
        if (n == 0) {
            return 1; // Si el factorial de 0 es 1
        } else {
            return n * factorial(n - 1);
        }
    }
}
