/*
Hacer un programa que muestre la media de los valores del vector
 */
package Primera;


public class Ejercicio019 {
     public static void main(String arg[]) {
        int datos[] = {14, 12, 15, 40, 50, 17};
        int divisor = 0;
        int aux = 0;
        int resultado = 0;
        
        for(int i=0; i<datos.length;i++){
            divisor = datos.length;
            aux = aux + datos[i];
            resultado = aux / divisor;
        }
       
            System.out.printf("La media de todos los valores del vector es = %d ", resultado);
        
     }
}
