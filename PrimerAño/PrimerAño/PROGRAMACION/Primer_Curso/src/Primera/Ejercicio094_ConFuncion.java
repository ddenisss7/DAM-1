/*
Implementar una función que devuelva el número de campanadas que se han escuchado a lo largo del día, hasta la hora que lepasemos. Teniendo en cuenta que a las 13 horas se toca 1, 
a las 14h,2... Implementar la función dos veces, una con recursividad y la otra sin ella.
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio094_ConFuncion {
    public static void main(String[] args) {
        int hora = 24; 

        System.out.println("Con recursividad: Hasta las " + hora + " horas se escucharon " + campanadas1(hora) + " campanadas.");
        System.out.println("Sin recursividad: Hasta las " + hora + " horas se escucharon " + campanadas2(hora) + " campanadas.");
    }

    //RECURSIVIDAD
    public static int campanadas1(int hora) {
        if (hora == 1) {
            return 1; 
        }

        int campanadasActuales;
        if (hora <= 12) {
            campanadasActuales = hora; 
        } else {
            campanadasActuales = hora - 12; 
        }

        return campanadasActuales + campanadas1(hora - 1); 
    }

    // SIN RECURSIVIDAD
    public static int campanadas2(int hora) {
        int totalCampanadas = 0;
        for (int h = 1; h <= hora; h++) {
            int campanadasActuales;
            if (h <= 12) {
                campanadasActuales = h; 
            } else {
                campanadasActuales = h - 12; 
            }
            totalCampanadas += campanadasActuales; 
        }
        return totalCampanadas;
    }
}
