/*
 * División entera mediante restas
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio013 {
    public static void main(String arg[]){
        int numA = 9;//dividendo
        int numa = numA;
        int numB = 2;//divisor
        int cont = 0;
        /*
        for(cont=0;numa>=numB;cont++)
            numa-=numB;
        System.out.printf("%d / %d = %d (division entera)\n", numA, numB, cont);
        */
        
        while(numa>=numB){
            numa-=numB;
            cont++;
        }
        System.out.printf("%d / %d = %d (division entera)\n", numA, numB, cont);
        
    }
}
