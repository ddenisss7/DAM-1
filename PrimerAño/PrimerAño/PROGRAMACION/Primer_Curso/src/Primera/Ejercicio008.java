/*
 * Bucle for(), nº fijo de iteraciones
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio008 {
    public static void main(String arg[]){
        for(int x = 0; x < 10; x++) // Postincrementativo: cont++ ; Preincremetativo: ++cont
            System.out.println("Cuenta: " + (x+1));
    }
}
