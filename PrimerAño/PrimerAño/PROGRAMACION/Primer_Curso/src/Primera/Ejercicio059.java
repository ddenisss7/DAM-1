/*
 * Metodo que cargue en fraseMod el contenido de frase sustutituyendo los epacios blancos por 'X'
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio059 {
    
    public static void ponX(char f[], char v[]){
        for(int i= 0; i < f.length; i++){
            v[i] = f[i];
            if(f[i]==' ')
                v[i] = 'X';
        }    
    }
    
    public static char[] ponX(char f[]){
        char v[] = new char[50];
        for(int i= 0; i < f.length; i++){
            v[i] = f[i];
            if(f[i]==' ')
                v[i] = 'X';
        }
        return v;
    }
    
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        char fraseMod[] = new char[50];
        ponX(frase,fraseMod);
        char fraseMod2[] = ponX(frase);
        System.out.println(fraseMod);
        System.out.println(fraseMod2);
    }
}
