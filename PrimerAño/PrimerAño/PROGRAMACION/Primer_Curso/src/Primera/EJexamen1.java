/*
 * Un numero es primo si sólamente es divisible por el mismo o por el 1
realizar una uncion que reciba un entero positivo y devuelva si es primo o no.
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class EJexamen1 {
    public static void main(String[] args) {
        int numero = 7; 
        boolean Primo = primoConverter(numero); 

        if (Primo) {
            System.out.println(numero + " es un número primo.");
        } else {
            System.out.println(numero + " no es un número primo.");
        }
    }

    
    public static boolean primoConverter(int numero) {
        
        if (numero <= 1) {
            return false;
        }

        
        for (int i = 2; i <= numero / 2; i++) {
            if (numero % i == 0) { 
                return false;
            }
        }
        return true; 
    }
}
