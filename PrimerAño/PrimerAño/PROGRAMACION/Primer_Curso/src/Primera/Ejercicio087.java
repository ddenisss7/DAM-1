/*
Meter una 'a' después de cada palabra
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio087 {
    public static void main(String args[]){
        String frase1 = "Había una vez un circo que alegraba siempre el corazón";
        
       // frase1 = frase1.replace(" ", "a ");
       // System.out.print(frase1);
     
        int posicion = frase1.indexOf(" ");
        while(posicion != -1){
            frase1 = frase1.substring(0, posicion).concat("a").concat(frase1.substring(posicion));
            posicion = frase1.indexOf(" ", posicion+2);
            
        }
        System.out.println(frase1);
    }
}
