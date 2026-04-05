/*
Funciones o metodos
 */
package Primera;

public class Ejercicio044 {
       public static void main(String arg[]){        
           String palabras;
           escribir();
           hablar("Buenos días");
           animalHabla("Me llamo Toby", "Guau, guau");
           
           //return devuelve algo asi que hay que guardarlo
           palabras = concatenar("En un lugar", "de La Mancha");
           System.out.println(palabras);
           
             System.out.printf("La suma de 345 + 55 es %d\n", suma(345,55));
       }
       
       public static void  escribir(){
           System.out.println("Hola");
       }
       
       public static void hablar(String frase){
           System.out.println(frase);
       }
       
       public static void animalHabla(String frase, String onomatopeya){
            System.out.printf("Hola %s : %s\n", frase, onomatopeya);
       }
       
       public static String concatenar(String frase1, String frase2){
           return frase1 + frase2;
       }
       
        public static int suma(int a, int b){
           return a + b;
       }
}

