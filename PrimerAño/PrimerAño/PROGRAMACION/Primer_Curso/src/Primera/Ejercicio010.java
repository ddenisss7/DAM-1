/*
 * Calcular el factirial de un numero
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio010 {
    public static void main(String arg[]){
        int num = 3;
        
        //Descendente
        int factd = 1;
        for(int x = num; x > 0; x--)
            factd*=x;
        System.out.println("factorial Des: " + factd);
        
        //Ascendente
        int facta = 1;
        for(int x = 1; x <= num; x++)
            facta*=x;
        System.out.println("factorial Asc: " + facta);
    }
}
