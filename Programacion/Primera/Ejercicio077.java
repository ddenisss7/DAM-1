/*
Mosidicar los caracteres de frase, de manera que las
vocales se conviertan de minuculas a mayusculas y viceversa.

El resto de los caracteres se sustituyen por '-'
 */
package Primera;


public class Ejercicio077 {
     public static void main(String arg[]) {
        char frase[] = {'m','A','n','n','n','a','n','a',' ','E','n','n','n','n',' ','l','A',' ','n','o','r','i','a', ' '};
        
        for(int i = 0; i < frase.length; i++)
            switch(frase[i]){
                case 'A': case 'E' : case 'I' : case 'O' : case 'U' :
                    frase[i] = Character.toLowerCase(frase[i]);
                    break;
                case 'a' : case 'e' : case 'i' :  case 'o' : case 'u':
                   frase[i] = Character.toUpperCase(frase[i]);
                    break;
                default:
                    frase[i] = '-';
            }
        
        System.out.println(frase);
        
     }
}
