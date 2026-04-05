package Segunda.Ejercicio02;

public class Mono extends Animal {
    String especie;
    boolean raboTrepador;

    public Mono(String especie, boolean raboTrepador, int ID, String fnac, String procedencia, double peso, boolean vacunado, char sexo) {
        //llamar al metodo constructor de la super clase (Animal)
        super(ID, fnac, procedencia, peso, vacunado, sexo);
        this.especie = especie;
        this.raboTrepador = raboTrepador;
    }
    
    
    
    
    @Override
    void hablar(){
        //atributos heredados (procedencia, peso, etc...
        System.out.printf("Soy un mono %s, que naci en %s, peso %.2f kilos. \n", especie, getProcedencia(), peso);
    }
}
