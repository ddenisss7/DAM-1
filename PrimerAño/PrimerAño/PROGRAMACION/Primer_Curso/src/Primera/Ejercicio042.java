/*
 * Metodo Burbuja
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio042 {
    public static void main(String arg[]){
        int v[]= {16,4,81,73,2,33,25};
        int aux;
        
        for(int i= 0; i < v.length-1; i++)
            for(int j=v.length-1; j > i; j--)
                if(v[j]<v[j-1]){
                    aux=v[j-1];
                    v[j-1]=v[j];
                    v[j]=aux;
                }    
    }
}
