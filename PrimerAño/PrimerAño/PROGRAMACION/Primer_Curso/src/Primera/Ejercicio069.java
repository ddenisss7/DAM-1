/*
 * Orden inverso por caracteres
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio069 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a',' '};
        int num = 2;
        char frase2[] = new char[num*frase.length];
        
        for(int i = 0; i<frase.length; i++)
                frase2[frase.length-i] = frase[i];
        System.out.println(frase2);
    }
}
