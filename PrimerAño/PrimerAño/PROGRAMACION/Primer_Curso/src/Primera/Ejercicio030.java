/*
 * Mostrar los kilos vendidos de cada producto
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio030 {
    public static void main(String arg[]){
        int kilos[/*fila*/][/*columna*/] = {{10, 20, 30, 40, 50},{50, 60, 70, 80, 80},{90, 100, 110, 120, 30}};
        String productos[] = {"Naranjas", "Manzanas", "Peras"}; //String es una clase, sus elementos son objetos en vez de  elementos.
        int ac_kilos;
        for(int i=0; i <kilos.length; i++){
            ac_kilos=0;
            for(int j=0; j < kilos[i].length; j++)
                ac_kilos+=kilos[i][j];
            System.out.printf("Se han vendido %d kilos de %s esta semana\n", ac_kilos, productos[i]);
                
        }
            
    }
}
