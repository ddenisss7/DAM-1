/*
 * Metodo insercion directa
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio043 {
    public static void main(String arg[]){
        int v[]= {16,4,81,73,2,33,25};

        int aux;
        
        for(int i=0; i < v.length-1; i++){
            int pos_m = i;            
            for(int j=i+1; j < v.length; j++)
                if(v[j]<v[pos_m])
                    pos_m = j;
            aux=v[i];
            v[i]=v[pos_m];
            v[pos_m]=aux;
        }  
        for(int j=0; j < v.length; j++)
            System.out.printf("%d ", v[j]);
        System.out.println();
    }
}
