/*
 * Implementar funcion que modifique la tabla multiplicando por lo correspondiente
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio054 {
    
    public static void ganado(int t[][], int v[]){
        for(int i= 0; i < t.length; i++)
            for(int j= 0; j < t[i].length; j++)
                t[i][j] *= v[i];
    }
    
    public static void main(String arg[]){
        int kilos[][] = {{5,6,9,23,7,14,0}, {16,8,4,33,15,21,2}};
        int precios[] = {6,7};
        
        ganado(kilos, precios); // kilos ya no muestra los kg, muestra lo ganado por dia.
        for(int i= 0; i < kilos.length; i++){
            System.out.println("Precio producto: " + precios[i] + "\nGanancias por dia: ");
            for(int j= 0; j <kilos[i].length; j++)
                System.out.print(kilos[i][j] + " ");
            System.out.println();
        }
    }
}
