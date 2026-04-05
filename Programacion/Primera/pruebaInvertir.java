/*
Invertir el contenido de los elementos
 */
package Primera;


public class pruebaInvertir {
      public static void main(String arg[]){
        int datos[] = {14, 12, 15, 100, 21, 17};
        int aux = 1;
        for (int cont = 0; cont<datos.length / 2; cont++){
            aux = datos[cont];
            
             datos[cont] = datos[datos.length - 1 - cont]; 
            datos[datos.length-cont-1] = aux;
        }
      }       
}