/*
 * Cadena de caracteres
 * Implementar funcion que da el numero de espacios de la cadena.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio058 {
    public static int espacios(char f[]){
        int cont = 0;
        for(int i= 0; i < f.length; i++)
            if(f[i]==' ')
                cont++;
        return cont;        
    }
    
    
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        //int espacios = espacios(frase);
        System.out.println("El numero de palabras es " + (espacios(frase)+1));
    }
}
