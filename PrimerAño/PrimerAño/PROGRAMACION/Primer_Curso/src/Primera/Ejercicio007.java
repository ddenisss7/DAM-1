/*
 * Mostrar por pantalla si un num es multiplo de otro o no lo es
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio007 {
    public static void main(String arg[]){
        int x = 21;
        int y = 3;
        //int aux=0;
        
        if(y > x){
            /*
            aux=y;
            y=x;
            x=aux;  
            */
            x = x+y;
            y = x-y;
            x = x-y;
        }            
            
        if(x % y == 0)
            System.out.println(x + " es multiplo de " + y);
        else
            System.out.println(x + " no es multiplo de " + y);
    }
}
