/*
 * copia 2 veces
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio068 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a','\n'};
        int num = 2;
        char frase2[] = new char[num*frase.length];
        
        int x = 0;
        /*
        for(int j = 0; j<num; j++)
            for(int i = 0; i<frase.length; i++, x++)
                frase2[x] = frase[i];
        */
        
        for(int i = 0; i<frase.length; i++, x++)
                frase2[x] = frase[i];
        for(int i = 0; i<frase.length; i++, x++)
                frase2[x] = frase[i];
        System.out.println(frase2);
    }
}
