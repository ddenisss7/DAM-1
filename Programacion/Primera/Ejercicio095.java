/*
Mostrar la unidad de cada número
 */
package Primera;

public class Ejercicio095 {
    
    //variable global (fuera del main) de Strings
    public static String[] tipo = {
            "unidades",
            "decenas",
            "centenas",
            "unidades de millar",
            "decenas de millar",
            "centenas de millar"
        };
    public static void main(String[] arg) {

        int num = 178432;

     

        /*int i = 0;
        int mostrar;

        while (num > 0) {
            mostrar = num % 10;
            System.out.printf("%d %s\n", mostrar, tipo[i++]);
            num = num / 10;
        }
        */
        
        
        mostrar(num, 0);
    }
    
    public static void mostrar(int num, int i){
        if(num > 0){
                //nota : preincrementativo (++i)
                
                
            mostrar(num/10, i+1);
            System.out.printf("%d %s\n", num % 10, tipo[i]);
        
        }
    }
    
}
