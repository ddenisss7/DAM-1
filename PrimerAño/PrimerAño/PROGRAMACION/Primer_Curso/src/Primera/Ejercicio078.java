/*
 * Orden alfabetico
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio078 {
    public static void burbuja_ordena(String v[]){
        String aux;
        for(int i= 0; i < v.length-1; i++)
            for(int j=v.length-1; j > i; j--)
                if(v[j].compareTo(v[j-1]) < 0){
                    aux=v[j-1];
                    v[j-1]=v[j];
                    v[j]=aux;
                }
    }
    
    public static void main(String arg[]){
        String nombres[] = {"Pepe", "Juan", "Maria", "Antonio", "Luis", "Jose", "Marco", "Marcos"};
        for(int i= 0; i < nombres.length; i++)
            burbuja_ordena(nombres);
    
        for(int i= 0; i < nombres.length; i++){
            System.out.print(nombres[i] + " ");
        System.out.println();
        }
    }
}
