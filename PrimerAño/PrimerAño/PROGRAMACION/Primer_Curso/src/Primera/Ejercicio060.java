/*
 * En mayusculas
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio060 {
        
    public static void mayusculas(char f[]){
        for(int i= 0; i < f.length; i++)
            f[i] = Character.toUpperCase(f[i]);
    }
    
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        mayusculas(frase);
        System.out.println(frase);
        }
}
