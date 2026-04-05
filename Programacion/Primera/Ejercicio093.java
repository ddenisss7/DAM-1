/*
Division entera, mediante restars y con recursividad
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio093 {
     public static void main(String arg[]) {
      int resultado = dividir(20, 4);
      System.out.println(resultado);
    }
    
    public static int dividir(int a, int b ){
        if (a < b) {
            return 0;  // dividendo mayor que divisor
        } else {
            return dividir(a - b, b) + 1; // Restamos el divisor al dividendo
        }
    }
}
