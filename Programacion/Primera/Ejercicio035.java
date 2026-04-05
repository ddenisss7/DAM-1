/* Mostrar por pantalla el nombre del alummno que ha obtenido las mejores notas y su media de notas. 
Tambien el nombre del alumno con peores notas y su media El nombre de la asignatura con mejores notas 
y su media El nombre de la asigntura con peores notas y su media */
package Primera;


public class Ejercicio035 {
    public static void main(String arg[]) {
        int notas[][] = {
            {1, 6, 4, 2},
            {4, 6, 7, 8},
            {6, 10, 10, 5},
            {3, 2, 9, 8},         
            {3, 2, 9, 8}
        };
        String alumnos[] = {"Rabazas", "Alex", "Hueto", "Adrian", "Jesus"};
        String asignaturas[] = {"Programacion", "Leng.Marcas", "Sistemas", "Bases de datos"};
        
        // Arrays de acumulación (inicializados a 0)
        double vAlumnosNota[] = {0, 0, 0, 0, 0};
        double vAsigNota[] = {0, 0, 0, 0};
     
        // Calcular sumas
        for(int i = 0; i < notas.length; i++){
            for(int j = 0; j < asignaturas.length; j++){
                vAlumnosNota[i] += notas[i][j];
                vAsigNota[j] += notas[i][j];
            }
        }
        
        // Calcular medias
        for(int i = 0; i < vAlumnosNota.length; i++){
            vAlumnosNota[i] /= asignaturas.length;
        }
        for(int j = 0; j < vAsigNota.length; j++){
            vAsigNota[j] /= alumnos.length;
        }
        
        // Mejor y peor alumno
        int posMejorAlumno = 0;
        int posPeorAlumno = 0;
        for(int i = 1; i < vAlumnosNota.length; i++){
            if(vAlumnosNota[i] > vAlumnosNota[posMejorAlumno]){
                posMejorAlumno = i;
            }
            if(vAlumnosNota[i] < vAlumnosNota[posPeorAlumno]){
                posPeorAlumno = i;
            }
        }
        
        // Mejor y peor asignatura
        int posMejorAsig = 0;
        int posPeorAsig = 0;
        for(int j = 1; j < vAsigNota.length; j++){
            if(vAsigNota[j] > vAsigNota[posMejorAsig]){
                posMejorAsig = j;
            }
            if(vAsigNota[j] < vAsigNota[posPeorAsig]){
                posPeorAsig = j;
            }
        }
        
        // Resultados
        System.out.printf("Mejor alumno: %s con media %.2f%n", alumnos[posMejorAlumno], vAlumnosNota[posMejorAlumno]);
        System.out.printf("Peor alumno: %s con media %.2f%n", alumnos[posPeorAlumno], vAlumnosNota[posPeorAlumno]);
        System.out.printf("Mejor asignatura: %s con media %.2f%n", asignaturas[posMejorAsig], vAsigNota[posMejorAsig]);
        System.out.printf("Peor asignatura: %s con media %.2f%n", asignaturas[posPeorAsig], vAsigNota[posPeorAsig]);
    }
}
