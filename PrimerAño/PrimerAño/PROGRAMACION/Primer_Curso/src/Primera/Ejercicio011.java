/*
 * Multiplicacion con sumas
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio011 {
    public static void main(String arg[]){
        int numA = 23;
        int numB = 80;
        int sol=0;
        for(int i=numA; i > 0; i--)
            sol+=numB;
        System.out.println(numA + " x " + numB + " = " + sol);
    }
}
