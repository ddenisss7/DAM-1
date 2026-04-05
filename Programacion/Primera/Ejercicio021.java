/*
Desplazar todos los elementos de un vector una posicion hacia la izquierda.
El primer elemento pasará a la ultima posición
 */
package Primera;


public class Ejercicio021 {
      public static void main(String arg[]) {
          int datos[] = {10, 20, 30, 40, 50, 60};
          int guarda = datos[datos.length - datos.length];
          
          for(int i = 0 ; i < datos.length - 1; i++){
              datos[i] = datos[i + 1];
          }
           datos[datos.length - 1] = guarda;
           
           for(int contador = 0; contador < datos.length; contador++){
               System.out.printf("%d\n", datos[contador]);
           }
            
      }
}
