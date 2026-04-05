/*
Metodo substring en la clase String
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio078 {
      public static void main(String arg[]) {
        String frase = "En un lugar de la Mancha, de cuyo nombre no quiero acordarme";
        int inicio = 7;
        int fin = 17;
        
        System.out.println(frase.substring(inicio, fin));
        //frase = frase.substring(inicio, fin);
        //System.out.println(frase);
        
        for(int i = 0; i <= frase.length(); i++){
            System.out.println(frase.substring(0, i));
        }
        
      } 
}
