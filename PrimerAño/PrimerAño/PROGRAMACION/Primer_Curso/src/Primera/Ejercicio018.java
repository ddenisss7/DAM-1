/*
 * Transformar los elementos del vector: los positivos se duplican y los neg son positivos
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio018 {
    public static void main(String arg[]){
        int datos[] = {10, -20, 30, -40, -50};
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
        
        System.out.println();
        
        for(int i=0; i<datos.length; i++){
            if(datos[i]<0)
                datos[i]*=(-1);
            else
                datos[i]*=2;
        }
        for(int i=0; i<datos.length; i++)
            System.out.println("dato " + i + " = " + datos[i]);
           
    }
}
