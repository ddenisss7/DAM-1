package Segunda.Ejercicio02;


public class Ejecutable {
    public static void main(String[] args){
        Mono a1;
        Perro a2; //se pueden declarar varias a la vex Perro a2, a3, a4...
        //el char con comillas simples
        a1 = new Mono("Gorila", false, 1, "12/07/2025", "Angola", 100.4, true, 'M');
        a2 = new Perro("Mestiza", "Zeus", 2, "05/05/2015", "Teruel", 30.5, true, 'M');
        
        a1.hablar();
        a2.hablar();
    }
}
