/*
 * Rotacion a la derecha
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio023 {
    public static void main(String arg[]){
        int datos[] = {10, 20, 30, 40, 50};
        for(int i=0; i<datos.length; i++){
            int guarda = datos[datos.length-1];
            for(int j=datos.length-1; j>0; j--)
                datos[j] = datos[j-1];
            datos[0] = guarda;
            for(int j=0; j<datos.length; j++)
            System.out.print(datos[j] + " ");
            System.out.println();
        }
    }
}
