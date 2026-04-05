/*
Ir mostrando el oontendio del vector, desplazando sus
elementos una posicion a la derecha, hasta que los 
valores queden como al principio.
 */
package Primera;

public class Ejercicio024 {
    public static void main(String[] args) {
        int datos[] = {10, 20, 30, 40, 50};
        
        for(int x = 0; x < datos.length; x++){
             // Guardamos el último elemento
            int guarda = datos[datos.length - 1];

            // Recorremos hacia atrás desplazando
            for (int i = datos.length - 1; i > 0; i--) {
              datos[i] = datos[i - 1];
            }

            // Ponemos el último en la primera posición
            datos[0] = guarda;

            // Imprimimos el array ya rotado
            for (int i = 0; i < datos.length; i++) {
                 System.out.printf(" %d ", datos[i]);
                   System.out.println(); 
                }
           
        }
    }
}



