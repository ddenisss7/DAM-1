package Segunda.Ejercicio01;

public class Programa {
    public static void main(String[] args){
        Persona p1, p2, p3;
        p2 = new Persona ("Pilar Alegria", "1111111B");
        
        
        p1 = new Persona("2000000A", "Perico Delgado", 1.78, "Segovia", "44002");
        
        p3 = new Persona("1234567V", "Pepe Gutierrez", 1.68, "Zaragoza", "50017");
       
        //para mostrar con una privada:
        p2.getNombre();
        
        p1.getPostal();
        
        //cambiar
        p3.mostrar();
        p2.mostrar();
       
        p2.setDireccion("Azaila City");
         //p3.direccion = "Calaceite";
        
        p2.mostrar();
        p3.mostrar();
    }
}
