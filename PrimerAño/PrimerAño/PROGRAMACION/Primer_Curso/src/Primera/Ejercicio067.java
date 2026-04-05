/*
 * frase2[] = frase1[] + subCadena[] en caracter
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio067 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a',' '};
        char caracter = 'a';
        char subCadena[] = {'A', 'B', 'C', 'D', 'E'};
        char frase2[] = new char[150];
        for(int i = 0; i<150; i++)
            frase2[i] = ' ';
        
        
        
        
        for(int i = 0, x = 0; i<frase.length; i++, x++){
            if(frase[i] == caracter){            
                for(int j = 0; j<subCadena.length; j++)
                    frase2[x++] = subCadena[j];
                x--;
            }else
                frase2[x] = frase[i];
        }
        
        System.out.print(frase2);
    }
}
