/*
Cadena de caracteres.
Implementar una funcion que devuelva el numero de espacios en blanco
que contiene la cadena llamada frase.
 */
package Primera;


public class Ejercicio058 {
    public static void main(String arg[]){
       char frase[] = {'H', 'o',' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p',' ', 'e', 'ó', 'n', 'b'};
       
       int guardar = contarEspacio(frase);
       
       System.out.printf("El numero de espacios en blanco es: %d\n", guardar);
       
    }
    public static int contarEspacio(char hola[]){
        
        int guardar = 0;
        int contador = 0;
        for( int i = 0; i < hola.length; i++){
            if(hola[i] == ' '){
                contador++;
            }
            guardar = contador;
        }
        return guardar;
    }
}
