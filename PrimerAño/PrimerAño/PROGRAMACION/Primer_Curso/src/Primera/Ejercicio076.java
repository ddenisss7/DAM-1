/*
 * Modificar los caracteres de una cadena, de manera que las vocales se conviertan de minuscula a mayuscula y viceversa.
 * El resto se sustituye por '-'
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio076 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','U','g','a','r',
            ' ','d','e',' ','l','A',' ','M','a','n','c','h','A'};
        
        for(int i = 0; i < frase.length; i++)
            // que caracter hay en frase[i]?
            switch(frase[i]){
                case 'A': case 'E': case 'I': case 'O': case 'U':
                    frase[i] = Character.toLowerCase(frase[i]);
                    break;
                case 'a': case 'e': case 'i': case 'o': case 'u':
                    frase[i] = Character.toUpperCase(frase[i]);
                    break;
                default: 
                    frase[i] = '-';
        }
        System.out.println(frase);    
    }
}
