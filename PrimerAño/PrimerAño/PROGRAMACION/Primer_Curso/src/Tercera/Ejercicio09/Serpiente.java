package Tercera.Ejercicio09; // Indica el paquete al que pertenece esta clase

import java.applet.Applet;     // Para dibujar imágenes desde un applet
import java.awt.Event;         // Para usar constantes de dirección (Event.RIGHT, etc.)
import java.awt.Graphics;      // Para dibujar gráficos
import java.awt.Image;         // Para manejar imágenes
import java.util.ArrayList;    // Para usar listas dinámicas

public class Serpiente { // Clase que representa la serpiente del juego

    ArrayList<Eslabon> eslabones; // Lista de eslabones que forman el cuerpo de la serpiente

    // Constructor: crea la serpiente con 10 eslabones iniciales
    public Serpiente(Image img){
        eslabones = new ArrayList<Eslabon>(); // Inicializa la lista

        // Añade 10 eslabones en horizontal, moviéndose hacia la derecha
        for(int i = 0; i < 10; i++)
            eslabones.add(new Eslabon(img, 200 - (Eslabon.TAM * i), 100, Event.RIGHT));
    }

    // Añade un nuevo eslabón al final de la serpiente
    public boolean anadir(Image img){
        Eslabon ultimo = ultimoEslabon();           // Obtiene el último eslabón
        int direccion = ultimo.getDireccion();      // Obtiene su dirección

        // Crea un nuevo eslabón en la posición apropiada según la dirección del último
        switch(direccion){
            case Event.RIGHT:
                eslabones.add(new Eslabon(img, ultimo.x - Eslabon.TAM, ultimo.y, direccion));
                break;
            case Event.LEFT:
                eslabones.add(new Eslabon(img, ultimo.x + Eslabon.TAM, ultimo.y, direccion));
                break;
            case Event.DOWN:
                eslabones.add(new Eslabon(img, ultimo.x, ultimo.y - Eslabon.TAM, direccion));
                break;
            case Event.UP:
                eslabones.add(new Eslabon(img, ultimo.x, ultimo.y + Eslabon.TAM, direccion));
                break;
        }
        return true; // Devuelve true para confirmar que se añadió
    }

    // Cambia la dirección del primer eslabón (la cabeza)
    public void mover(int direccion){
        primerEslabon().setDireccion(direccion);
    }

    // Devuelve el primer eslabón (la cabeza)
    public Eslabon primerEslabon(){
        return eslabones.get(0);
    }

    // Devuelve el último eslabón (la cola)
    public Eslabon ultimoEslabon(){
        return eslabones.get(eslabones.size() - 1);
    }

    // Actualiza el movimiento de la serpiente
    public void update(){
        for(Eslabon eslabon : eslabones)
            eslabon.update(); // Mueve cada eslabón en su dirección actual

        // Cada eslabón adopta la dirección del que va delante, de atrás hacia adelante
        for(int i = eslabones.size() - 1; i > 0; i--)
            eslabones.get(i).setDireccion(eslabones.get(i - 1).getDireccion());
    }

    // Dibuja todos los eslabones de la serpiente
    public void paint(Graphics g, Applet s){
        for(Eslabon eslabon : eslabones)
            eslabon.paint(g, s);
    }
}
