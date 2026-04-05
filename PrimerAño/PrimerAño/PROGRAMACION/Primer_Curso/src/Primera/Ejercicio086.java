/*
 * .toString
 * Meter frase1 en frase2 pero con los caracteresen orden inverso
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio086 {
    public static void main(String arg[]){
        String frase = "Habia una vez, un ciro, que alegraba siempre el corazon";
        String frase2 = "";
        for(int i = frase.length()-1; i >= 0; i--){
                frase2 = frase2.concat(Character.toString(frase.charAt(i)));
            }
        System.out.println(frase2);        
    }
}
