/*
 * Eliminar subcadena
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio074 {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','r','c','h','a'};
        char cadena[] = {'a','r'};
        int lf = frase.length;
        //for(int i= 0; i < frase.length; i++)
        int i = 0;
        while(i < lf - cadena.length){
            if(cadena[0] == frase[i]){
                int j = 1;
                while(j < cadena.length && cadena[j] == frase[i+j]){ //i es la posicion y j el desplazamiento
                    j++;
                }
                if(j == cadena.length){
                    for(int x = cadena.length-1; x >= 0; x--){
                        for(int k = i; k<lf-1; k++)
                            frase[k] = frase[k+cadena.length-1];
                        frase[lf-1] = ' ';
                        lf--;
                    }
                }
            }
            i++;
        }
        System.out.println(frase);
    }
}
