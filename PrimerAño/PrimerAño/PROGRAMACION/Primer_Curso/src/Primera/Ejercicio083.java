/*
 * Eliminar espacios en blanco sin usar .replace
 * Usar: .indexOF .concat .subString
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio083 {
    public static void main(String arg[]){
        String frase = "Habia una vez, un ciro, que alegraba siempre el corazon";
        int espacio = frase.indexOf(' ');
        
        while(espacio != -1){
            frase = frase.substring(0, espacio).concat(frase.substring(espacio+1));
            espacio = frase.indexOf(' ', espacio+1);
        }
        
        System.out.println(frase);
    }
}
