/*
 * Clase String y sus funciones .length() y .charAt()
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio077 {
    public static void main(String arg[]){
        String frase = "En un lugar de la Mancha, de cuyo nombre no quiero acordarme";
        char cadena[] = new char[150];
        
        for(int i = 0; i<frase.length(); i++) //length() es una funcion de la clase String
            System.out.printf(" %c",frase.charAt(i)); // coge el indice i de frase
        System.out.println();
        for(int i = 0; i<frase.length(); i++) //length() es una funcion de la clase String
            cadena[i] = frase.charAt(i);
        System.out.println(cadena);
    }
}
