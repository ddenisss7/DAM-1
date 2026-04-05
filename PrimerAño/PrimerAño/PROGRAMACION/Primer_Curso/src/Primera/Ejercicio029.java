/*
 * Suma de filas y suma de columnas
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio029 {
    public static void main(String arg[]){
        int tabla[/*fila*/][/*columna*/] = {{10, 20, 30, 40},{50, 60, 70, 80},{90, 100, 110, 120}};
        int ac_fila[] = {0, 0, 0};
        int ac_col[] = {0, 0, 0, 0};
        for(int i=0; i <ac_fila.length; i++)
            for(int j=0; j < ac_col.length; j++){
                ac_fila[i]+=tabla[i][j];
                ac_col[j]+=tabla[i][j];
        }
        for(int i=0; i <ac_fila.length; i++)
            System.out.print(ac_fila[i] + " ");
        System.out.println();
        for(int j=0; j < ac_col.length; j++)  
            System.out.print(ac_col[j] + " ");
        System.out.println();
    }
}
