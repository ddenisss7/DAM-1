/*
Implementar una funcion que devuelva el nuneor de campanadas que
se han escuchado a lo largo del dia, hasta la hora que le pasemos.
Teniendo en cuenta que a las 13 horas se toca 1, a las 14 h. 2, ...
Implementar la funcion dos veces, una con recursividad y la otra
sin ella
 */
package Primera;


public class Ejercicio094 {
    public static void main(String arg[]) {
        
        int horas = 14;
        int campanada = 0;
        
        
        campanada = campanaSinR(horas);
        
        System.out.println("habra " + campanada + " campanadas");
        
        
        campanada = campanaConR(horas);
        
        System.out.println("habra " + campanada + " campanadas");
        
    }
    
    //SIN RECURSIVIDAD
    private static int campanaSinR(int horas) {
        int campanada = 0;
        for (int i = 1; i <= horas; i++) {
            int guardar = i;
            if (guardar > 12) {
                guardar -= 12;
                campanada += guardar;
            } else { 
                campanada += guardar;
            }
        }
        return campanada;
    }
    
    //CON RECUSIVIDAD
    private static int campanaConR(int horas) {
        if (horas == 1) {
            return 1;
        } else {
            int guardar = horas;
            if (guardar > 12) {
                guardar -= 12;
            }
            return campanaConR(horas - 1) + guardar;
            
            //Tambien se puede asi sin hacer el if de mayor de 12
            // return campanaConR(horas - 1) + (horas > 12 ? horas - 12 : horas);
        }
    }
}
