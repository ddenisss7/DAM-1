/*
 * Declaracion y manipulacion de vectores.
 * Modificar cada elemento del vector multiplicandolo por 2.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio014 {
    public static void main(String arg[]){
        int datos[] = {17, 33, 4, 95, 170};
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
            //System.out.printf("datos[%d] = %d\n", i, datos[i]);
        System.out.println();    
        for(int i=0; i<datos.length; i++){
            datos[i]*=2;
            System.out.println("dato (x2) " + i + " = " + datos[i]);
        }
        
    }
}
