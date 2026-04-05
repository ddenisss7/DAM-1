/*
 * Implementar metodo que devuelva vector donde se acumulen los kilos de cada producto.
 * El main muestra los kilos totales or proucto (nombre y numero)
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio056 {
    
    public static int[] total(int k[][]){
        int t[] = new int[2];
        for(int i= 0; i < k.length; i++)
            for(int j= 0; j < k[i].length; j++)
                t[i] += k[i][j];
        return t;
    }
    
    public static void main(String arg[]){
        int kilos[][] = {{5,6,9,23,7,14,0}, {16,8,4,33,15,21,2}};
        String productos[] = {"Peras","Manzanas"};
        
        int total[] = total(kilos);
        for(int i= 0; i < kilos.length; i++)
                System.out.println(productos[i] + " - " + total[i]);
    }
}
