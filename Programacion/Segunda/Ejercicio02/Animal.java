package Segunda.Ejercicio02;

//no se puede instanciar la clase animal poque es abstracta
public abstract class Animal {
    int ID;
    String fnac;
    private String procedencia;
    double peso;
    boolean vacunado;
    char sexo;

    public Animal(int ID, String fnac, String procedencia, double peso, boolean vacunado, char sexo) {
        this.ID = ID;
        this.fnac = fnac;
        this.procedencia = procedencia;
        this.peso = peso;
        this.vacunado = vacunado;
        this.sexo = sexo;
    }

    //solo hace falta el get, para pasar el dato
    public String getProcedencia() {
        return procedencia;
    }

    public void setProcedencia(String procedencia) {
        this.procedencia = procedencia;
    }
    
    
       
        
    // se declara ahi y obliga a las subclases a implementar ese metodo
    abstract void hablar();
}

