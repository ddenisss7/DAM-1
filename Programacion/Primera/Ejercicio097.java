/*
Un número es primo si solamente es divisble por si mimso y por el 1.
Realizar una funcion que reciba un entero positivo y devulva si el primo o no.

(con boolean)
 */
package Primera;


public class Ejercicio097 {
    public static void main(String[] arg) {
        
        if (esPrimo(19)) {
            System.out.println("Es primo");
        } else {
            System.out.println("No es primo");
        }

        
    }
    public static boolean esPrimo(int numero){
        int i = 2;
        while(numero % i != 0)
            i++;
        return (i == numero);    
    }
}
