/*
 * Metodo de ordenacion
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio049 {
    //Procedimiento que ordena un vector de enteros mediante el metodo burbuja
    public static void burbuja_ordena(int v[]){
        int aux;
        for(int i= 0; i < v.length-1; i++)
            for(int j=v.length-1; j > i; j--)
                if(v[j]<v[j-1]){
                    aux=v[j-1];
                    v[j-1]=v[j];
                    v[j]=aux;
                }
    }
    
    public static void main(String arg[]){
        int v[]= {16,4,81,73,2,33,25};
        burbuja_ordena(v);
        for(int j=0; j < v.length; j++)
            System.out.print(v[j] + " ");
        System.out.println();
    }
    
}
