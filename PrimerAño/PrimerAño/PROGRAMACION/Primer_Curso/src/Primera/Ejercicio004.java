/*
 * Mayor de los 3
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio004 {
    public static void main(String arg[]){
        int x = 3;
        int y = 2;
        int z = 6;
        /*
        if(x > z && x > y)
            System.out.println("El mayor es x: " + x);
        else if(y > z && y > x)
            System.out.println("El mayor es y: " + y);
        else
            System.out.println("El mayor es z: " + z);
        */
        
        if(x > y)
            if(x > z)
               System.out.println("El mayor es x: " + x); 
            else
               System.out.println("El mayor es z: " + z);
        else
            if(y > z)
               System.out.println("El mayor es y: " + y); 
            else
               System.out.println("El mayor es z: " + z);
    }
    
}
