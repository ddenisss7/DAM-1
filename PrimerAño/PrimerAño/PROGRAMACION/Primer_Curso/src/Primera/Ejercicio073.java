/*
 * Eliminar caracer
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio073 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        char caracter = 'n';
        int lf = frase.length;
        for(int i = 0; i < lf; i++)
            if(frase[i] == caracter){
                for(int j = i; j<lf-1; j++)
                    frase[j] = frase[j+1];
                frase[lf-1] = ' ';
                lf--;
            }
        System.out.println(frase);
    }
}
