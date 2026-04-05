/*
 * Implementar una funcion que devuelva el maximo de un vector
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio046 {
    // Pre: true
    // Post: mayor = max(v[i])
    public static int mayor(int v[]){
        int pos_M = 0;
        for(int i = 1; i < v.length; i++)
            if(v[i] > v[pos_M])
                pos_M = i;
        return v[pos_M];
    }
    
    public static void main(String arg[]){
        int v1[] = {102,56,6,34,10,4,32};
        int v2[] = {83,6,42,72,49,24,16};
        System.out.println("El maximo de v1 es: " + mayor(v1) + " y el de v2: " + mayor(v2));
    }
}
