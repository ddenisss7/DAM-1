/*
 * String.replace();
 * String.indexOf();
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio080 {
    public static void main(String arg[]){
        String frase = "En un lugar lugar de la Mancha, de cuyo lugar no quiero acordarme.";
        frase = frase.replace('a','X'); // devuelve un string
        System.out.println(frase);
        
        frase=frase.replace("lugXr","sitio");
        System.out.println(frase);
        int num;
        num = frase.indexOf("sitio"); // primer indice de la palabra
        System.out.println(num);
        num = frase.indexOf("sitio",num+1); // busca a partir de la posicion num+1
        System.out.println(num);
        System.out.println();
        int cont = 0;
        int posicion = frase.indexOf("sitio");        
        while(posicion != -1){
            cont++;
            System.out.println(cont + "_" + posicion);
            posicion = frase.indexOf("sitio", posicion+1);
        }
    }
}
