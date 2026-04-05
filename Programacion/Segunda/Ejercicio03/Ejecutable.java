package Segunda.Ejercicio03;

import Segunda.Ejercicio02.*;


public class Ejecutable {
    public static void main(String[] args) throws Exception{
        nif n1, n2;
        n1 = new nif(34565589);
        //n2 = new nif(34565589, 'Y');

        
        n1.mostrar();
        //n2.mostrar();
        
        //try es una instruccion para el tratamiento de excepciones (errores)
        try{
            System.out.println("Hola " + (20/0));
            //se puede poner mas de un catch
        } catch(ArithmeticException e){
            System.out.println("Se ha producido un ERROR" + e.getMessage());
        }
            
            System.out.println("Adios");
            
    }
}
