/*
Sobre frase1, insertar una  'a' despues de cada palabra
 */
package Primera;

public class Ejercicio087 {
    public static void main(String[] args) {
        String frase1 = "Habia una vez un circo que alegraba siempre el corazón";

        int inicio = 0;
        int fin = frase1.indexOf(' ', inicio);

        // Mientras haya un espacio (entre palabras)
        while (fin != -1) {
            // Insertamos 'a' justo antes del espacio encontrado
            frase1 = frase1.substring(0, fin) + "a" + frase1.substring(fin);

            // Avanzar inicio: saltamos la 'a' que acabamos de insertar y el espacio
            inicio = fin + 2;

            // Buscar el siguiente espacio a partir de la nueva posición
            fin = frase1.indexOf(' ', inicio);
        }

        // Añadir 'a' al final de la última palabra
        frase1 = frase1 + "a";

        System.out.println(frase1);
        
        //OTRA FORMA, FORMA AGUSTIN
        
        int posicion = frase1.indexOf(" ");
        while(posicion != -1){
            
            //de palabra a palabra
            frase1 = frase1.substring(0, posicion).concat("A").concat(frase1.substring(posicion));
            posicion = frase1.indexOf(" ", posicion + 2);
            
        }
        
         System.out.println(frase1);
        
    }
}
