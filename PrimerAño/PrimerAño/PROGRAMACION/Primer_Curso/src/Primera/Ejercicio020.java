/*
 * Todos los elementos se mueven 1 pos a la izq y el primero se pone al final del vector.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio020 {
    public static void main(String arg[]){
        int datos[] = {10, 20, 30, 40, 50};
        int aux;
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
        
        System.out.println();
        for(int i=0; i+1<datos.length; i++){
            aux = datos[i+1];
            datos[i+1] = datos[i];
            datos[i] = aux;
        }
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]); 
        
        /*
        int guarda = datos[0];
        for(int i=0; i+1<datos.length; i++)
            datos[i] = datos[i+1];
        datos[datos.length-1] = guarda;
        */
    }
}
