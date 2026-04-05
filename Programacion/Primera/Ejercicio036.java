/*
Sacar el listado de DIECES  
 */
package Primera;

public class Ejercicio036 {
    public static void main(String arg[]) {
        int notas[][] = {
            {1, 6, 4, 10},
            {4, 6, 7, 8},
            {6, 10, 10, 5},
            {3, 2, 9, 8},         
            {3, 2, 9, 8}
        };
        String alumnos[] = {"Rabazas", "Alex", "Hueto", "Adrian", "Jesus"};
        String asignaturas[] = {"Programacion", "Leng.Marcas", "Sistemas", "Bases de datos"};

        for(int i = 0; i < alumnos.length; i++){
            int contador = 0; // cuenta los dieces de este alumno
            for(int j = 0; j < asignaturas.length; j++){
                if(notas[i][j] == 10){
                    contador = contador + 1;   // equivalente a contador++
                }
            }
            System.out.printf("El alumno %s ha sacado %d dieces%n", alumnos[i], contador);
        }
    }
}
