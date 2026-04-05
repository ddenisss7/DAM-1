/*
 * Todos los elementos se mueven 1 pos a la derch y el ultimo se pone al inicio del vector.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio021 {
    public static void main(String arg[]){
        int datos[] = {10, 20, 30, 40, 50};
        int aux;
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
        
        System.out.println();
        /* Metodo bublee simplificdo
        for(int i=datos.length-1; i>0; i--){
            aux = datos[i];
            datos[i] = datos[i-1];
            datos[i-1] = aux;
        }*/
        // Con guarda
        int guarda = datos[datos.length-1];
        for(int i=datos.length-1; i>0; i--)
            datos[i] = datos[i-1];
        datos[0] = guarda;
        
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
    }
}
