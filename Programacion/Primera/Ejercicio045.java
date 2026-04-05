/*
 Implementar una función que devuelva el valor máximo de un vector
*/
package Primera;

public class Ejercicio045 {
    public static void main(String[] args) {
        int vPral[] = {25, 2, 73, 81, 16, 4, 33};
        int vector2[] = {25, 2, 73, 81, 16, 4, 33, 57, 43, 38, 99};
        
        int max = maximo(vPral);
        
         int maxDos = maximo(vector2);
         
        System.out.println("El valor máximo del vector 1 es: " + max);
        System.out.println("El valor máximo del vector 2 es: " + maxDos);
    }

    public static int maximo(int v1[]) {
        int posMax = 0;  // Suponemos que el primer elemento es el máximo
        for (int i = 1; i < v1.length; i++) {
            if (v1[i] > v1[posMax]) {
                posMax = i;
            }
        }
        return v1[posMax];
    }
}
