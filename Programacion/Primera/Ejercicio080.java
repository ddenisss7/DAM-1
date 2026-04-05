/*
Ordenar el vector en orden alfabético
Usando la función compareTo()
*/
package Primera;

public class Ejercicio080 {
    public static void main(String[] args) {
        String nombres[] = {"Maria", "Pepe", "Juan", "Antonio", "Luisa"};
        String inter;

        // Método burbuja con compareTo()
        for (int contador = 0; contador < nombres.length - 1; contador++) {
            for (int i = 0; i < nombres.length - 1 - contador; i++) {
                if (nombres[i].compareTo(nombres[i + 1]) > 0) {
                    inter = nombres[i];
                    nombres[i] = nombres[i + 1];
                    nombres[i + 1] = inter;
                }
            }
        }

      
        System.out.println("Nombres ordenados alfabéticamente:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }
}
