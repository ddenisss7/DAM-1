/*
 * Invertir el orden del vector
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio017 {
    public static void main(String arg[]){
        int datos[] = {10, 20, 30, 40, 50, 60, 70, 80, 90};
        int aux;
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
        
        System.out.println();
        
        for(int i=0; i<datos.length/2; i++){
            aux = datos[datos.length-(i+1)];
            datos[datos.length-(i+1)] = datos[i];
            datos[i] = aux;
        }
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
           
    }
}
