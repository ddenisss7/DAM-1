package Segunda.Ejercicio01;

public class Persona {
    //Si pones private estas obligado a sacar su get y set para mostralo en
    //el programa
    private String nombre;
    private String nif;
    private double altura;
    private String direccion;
    private String postal;
    
    //Espera recibir
    public Persona(String nif, String nom, double alt, String dir, String post){
        nombre = nom;
        // en vez de esto nif = nif;, poner esto:
        this.nif = nif;
        this.altura = alt;
        this.direccion = dir;
        this.postal = post;
    }
    
    public Persona(String nom, String nif){
        this(nif, nom, 0, "No lo sé", "Tampoco");
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nom){
        nombre = nom;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public void mostrar(){
        System.out.printf("Hola, me llamo %s, mi NIF es %s, mido %.2f, mi direccion es %s con codigo postal %s\n", nombre, nif, altura, direccion, postal);
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
      
    
    //Getter y setter de postal

    public String getPostal() {
        return postal;
    }

    public void setPostal(String postal) {
        this.postal = postal;
    }
    
    
    
}
