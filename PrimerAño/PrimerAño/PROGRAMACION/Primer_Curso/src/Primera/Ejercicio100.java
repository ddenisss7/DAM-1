/*
 Realizar una función que reciba una cadena de carateres y devuelva el número de palabras que contienen
al menos una vocal
 */
package Primera;

/**
 *
 * @author dmaic
 */

public class Ejercicio100 {
    public static void main(String args[]) {
        String frase = "En un patito muy bonito habitaban cinco gatitos muy peluchitos";
        int resultado = contarPalabrasConVocales(frase);
        System.out.println("Número de palabras con al menos una vocal: " + resultado);
    }

    public static int contarPalabrasConVocales(String frase) {
        frase = frase.toLowerCase(); 
        int contador = 0;
        int tieneVocal = 0;

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);

            
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                tieneVocal = 1; 
            }

            
            if (c == ' ' || i == frase.length() - 1) {
                if (tieneVocal == 1) {
                    contador++; 
                }
                tieneVocal = 0; 
            }
        }

        return contador;
    }
}
