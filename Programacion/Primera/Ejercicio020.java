/*
Desplazar todos los elementos de un vector una posicion hacia la derecha.
El último elemento pasará a la primera posición
 */
package Primera;


public class Ejercicio020 {
      public static void main(String arg[]) {
          int datos[] = {10, 20, 30, 40, 50, 60};
          int guarda = datos[datos.length - 1];
          
          for(int i = datos.length - 1 ; i > 0; i--){
              datos[i] = datos[i - 1];
          }
           datos[0] = guarda;
           
           for(int contador = 0; contador < datos.length; contador++){
               System.out.printf("%d\n", datos[contador]);
           }
            
      }
}
