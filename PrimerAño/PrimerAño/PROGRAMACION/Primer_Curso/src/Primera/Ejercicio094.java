/*
Calcular el total de campanadas que da un reloj de cuco cada hora. Es un acumulativo;
a la 1 da 1 campanada
a las 2, 2.
a las 3, 3...

PERO a partir de las 12, las campanadas se resetean, es decir, a las 13:00 darán 1 campanada


 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio094 {
    public static void main(String[] args) {
        imprimirCampanadas();
    }

    public static void imprimirCampanadas() {
        for (int hora = 1; hora <= 24; hora++) {
            int campanadas;
            if (hora <= 12) {
                campanadas = hora; 
            } else {
                campanadas = hora - 12; // Después de las 12, reinicia restando 12
            }
            System.out.println("Las " + hora + " horas tienen " + campanadas + " campanadas");
        }
    }
}
