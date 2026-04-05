/*
Mostrar por pantalla si un numero es multiplo de otro o no lo es
 */
package Primera;
public class Ejercicio007 {
    public static void main(String arg[]){
        int a = 7;
        int b = 21;
        int aux;
        
        if(b > a){
            
       
            aux = a;
            a = b;
            b = aux;
             }
   
    if ((a % b) == 0)
      System.out.printf("%d es multiplo de %d ", a, b);
      else
        System.out.printf("%d NO es multiplo de %d ", b, a);
     }
}



/*
  int a, b;
        a = 7;
        b = 21;
        if(a > b)   
            if((a % b) == 0)
             System.out.printf("%d es multiplo de %d ", a, b);
                else
             System.out.printf("%d NO es multiplo de %d ", a, b);
        else
             if((b % a) == 0)
             System.out.printf("%d es multiplo de %d ", b, a);
                else
             System.out.printf("%d NO es multiplo de %d ", b, a);
*/