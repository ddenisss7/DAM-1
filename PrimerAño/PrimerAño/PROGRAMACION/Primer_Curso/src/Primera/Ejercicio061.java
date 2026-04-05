/*
 * 
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio061 {
    
    public static void sustituir(char f[], char sir, char suto){
        for(int i= 0; i < f.length; i++)
            if(f[i] == sir)
                f[i] = suto;
    }
    
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        char sustituir = 'a';
        char sustituto = 'X';
        sustituir(frase,sustituir,sustituto);
        System.out.println(frase);
        }
}
