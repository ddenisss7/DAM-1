/*
 * Espejo
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio070 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a',' '};
        int num = 2;
        char frase2[] = new char[num*frase.length];
        int x = 0;
        
        for(int i = 0; i<frase.length; i++, x++)
                frase2[x] = frase[i];
        for(int i = frase.length-1; i>=0; i--, x++)
                frase2[x] = frase[i];
        System.out.println(frase2);
    }
}
