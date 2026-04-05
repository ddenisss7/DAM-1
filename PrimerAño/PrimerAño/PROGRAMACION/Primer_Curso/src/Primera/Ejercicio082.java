/*
 * Reemplazar una subcadena por ella misma en mayuscula
 * String.concat()
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio082 {
    public static void main(String arg[]){
        String frase[] = {"en un lugar", " en la Mancha", ", de cuyo nombre", " no quiero acordarme."};
        String subCadena = "en";
        
        for(int i = 0; i < frase.length; i++)
            frase[i] = frase[i].replace(subCadena, subCadena.toUpperCase());
        
        for(int i = 1; i < frase.length; i++)
            frase[0] = frase[0].concat(frase[i]);
        System.out.println(frase[0]);
        
    }
}
