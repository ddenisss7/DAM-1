package Segunda.Ejercicio03;

public class nif {
    public int dni;
    public char letra;
    //final es un modificador que sirve para declarar al atributo al qur se aplica como constante
    public final char tabla[] = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};
    
    
    public nif(int dni, char letra) throws Exception{
        this.dni = dni;
        if(letra != tabla[dni%23])
             throw new Exception("Has calculado mal la letra");
        this.letra = letra;
    }

    public nif(int dni) {
        this.dni = dni;
        letra = tabla[dni%23];
    }
    
      
    public void mostrar(){
        System.out.printf("Mi dni es %d y mi letra es %s\n", dni, letra);
    }
     
     
}
