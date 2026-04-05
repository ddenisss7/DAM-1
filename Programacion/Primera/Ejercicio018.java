/*
Transformar los elementos del vector, de manera que los
valores negativos se conviertan en positivos y lo que 
ya eran positivos se multipliquen por 2
*/
package Primera;

public class Ejercicio018 {
    public static void main(String arg[]) {
        int datos[] = {14, 12, 15, -100, -21, 17};

        System.out.println("Transformación de los datos:");
        for (int contador = 0; contador < datos.length; contador++) {
            if (datos[contador] < 0) {
                // Si es negativo → lo paso a positivo
                datos[contador] = datos[contador] * -1;
                System.out.printf("%d\n", datos[contador]);
                
            } else {
                
                // Si es positivo → lo multiplico por 2
                datos[contador] = datos[contador] * 2;
                System.out.printf("%d\n", datos[contador]);
            }
        }
    }
}
