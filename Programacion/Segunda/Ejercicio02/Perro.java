package Segunda.Ejercicio02;

//hereda la clase animal
public class Perro extends Animal {
    String raza;
    String nombre;

    public Perro(String raza, String nombre, int ID, String fnac, String procedencia, double peso, boolean vacunado, char sexo) {
        super(ID, fnac, procedencia, peso, vacunado, sexo);
        this.raza = raza;
        this.nombre = nombre;
    }
    
     @Override
    void hablar(){
        System.out.printf("Woaf Woaf, soy un perro, mi raza es %s, mi nombre es %s, naci el %s, mi peso es %.2f kg. \n", raza, nombre, fnac, peso);
    }
    
}


