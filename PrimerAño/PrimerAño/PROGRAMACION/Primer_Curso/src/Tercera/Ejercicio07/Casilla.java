package Tercera.Ejercicio07; // Paquete del ejercicio

import java.applet.Applet;     // Para cargar y dibujar imágenes
import java.awt.Graphics;      // Para dibujar en pantalla
import java.awt.Image;         // Para trabajar con imágenes

public class Casilla { // Clase que representa una casilla del juego (una carta)

    public static final int DIM = 100; // Dimensión de la casilla (100x100 píxeles)

    private Image reverso;     // Imagen del reverso (cara oculta de la carta)
    private Image donut;       // Imagen del donut (cara visible)
    private boolean descubierta = false; // Indica si está descubierta o no
    private int x, y;          // Posición en pantalla

    // Constructor: inicializa la casilla con sus imágenes y posición
    public Casilla(Image reverso, Image donut, int x, int y){
        this.reverso = reverso;   // Imagen trasera
        this.donut = donut;       // Imagen visible (el "donut")
        this.x = x;               // Coordenada X
        this.y = y;               // Coordenada Y
    }

    // Método que pinta la casilla en pantalla
    public void paint(Graphics g, Applet a){
        // Si está descubierta, muestra el donut
        if (descubierta) {
            g.drawImage(donut, x, y, a);
        } else {
            // Si no, muestra el reverso
            g.drawImage(reverso, x, y, a);
        }
    }

    // Marca si la casilla está descubierta
    public void setDescubierta(boolean d){
        descubierta = d;
    }

    // Devuelve si la casilla está descubierta
    public boolean getDescubierta(){
        return descubierta;
    }

    // Devuelve la imagen del donut
    public Image getDonut(){
        return donut;
    }

    // Cambia la imagen del donut (útil para barajar)
    public void setDonut(Image i){
        donut = i;
    }

    // Comprueba si el punto (x2, y2) está dentro de los límites de la casilla
    public boolean contains(int x2, int y2){
        return ((x2 >= x) && (x2 <= x + DIM) &&
                (y2 >= y) && (y2 <= y + DIM));
    }
}
