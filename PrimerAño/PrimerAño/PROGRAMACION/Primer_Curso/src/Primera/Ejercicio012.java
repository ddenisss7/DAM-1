/*
 * Variaciones de tantos elementos tomados de n en n
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio012 {
    public static void main(String arg[]){
        int numA = 6; //mayor
        int numB = 4; //menor
        //Descendente
        int factd = 1;
        for(int x = numA; x > numB; x--)
            factd*=x;
        System.out.printf("Variaciones de %d elementos tomados de %d en %d son %d.\n", numA, numB, numB, factd);
        }
}
