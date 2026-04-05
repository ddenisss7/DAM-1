/*
 * Funciones o métodos
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio045 { // public es un modificador, es una clase publica
    public static void escribir(){
        System.out.print("Hola Mundo!! \n");
    }
    
    public static void hablar(String frase){
        System.out.println(frase);
    }
    
    public static void animal_habla(String frase, String onomatopeya){
        System.out.println(frase+" "+onomatopeya);
    }
    
    public static String concatenar(String frase1, String frase2){
        System.out.println();
        return frase1 + frase2;
    }
    
    public static int suma(int num1, int num2){
        return num1+num2;
    }
    
    public static void main(String arg[]){
        String palabras;
        escribir();
        hablar("WuW");
        animal_habla("hola","miau");
        System.out.println(concatenar("hola ","MUNDO"));
        System.out.print(suma(3,5)+ "\n");
    }
}
