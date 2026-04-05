/*
 * Media
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio019 {
    public static void main(String arg[]){
        int datos[] = {10, 20, 30, 40, 50};
        int suma = 0;
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
        
        System.out.println();
        
        for(int i=0; i<datos.length; i++)
            suma+=datos[i];
        int media = suma/datos.length;
        System.out.println("Media: " + media);        
           
    }
}
