package Tercera.Ejercicio09; // Define el paquete donde está la clase

import java.applet.Applet;     // Para contexto gráfico (dibujar imágenes)
import java.awt.Event;         // Para usar constantes como UP, DOWN, LEFT, RIGHT
import java.awt.Graphics;      // Para pintar en pantalla
import java.awt.Image;         // Para manejar imágenes

public class Eslabon { // Clase que representa un eslabón del cuerpo de la serpiente

    public static final int TAM = 20; // Tamaño fijo de cada eslabón (20x20 píxeles)

    int x, y;        // Coordenadas del eslabón en pantalla
    int direccion;  // Dirección actual del movimiento (usando constantes de Event)
    Image img;      // Imagen del eslabón

    // Constructor: recibe imagen, posición y dirección inicial
    public Eslabon(Image img, int x, int y, int direccion){
        this.img = img;           // Guarda la imagen
        this.x = x;               // Posición horizontal
        this.y = y;               // Posición vertical
        this.direccion = direccion; // Dirección de movimiento
    }

    // Método que actualiza la posición del eslabón según su dirección
    public void update(){
        switch(direccion){
            case Event.RIGHT:
                x += TAM; // Mueve hacia la derecha
                break;
            case Event.LEFT:
                x -= TAM; // Mueve hacia la izquierda
                break;
            case Event.DOWN:
                y += TAM; // Mueve hacia abajo
                break;
            case Event.UP:
                y -= TAM; // Mueve hacia arriba
                break;
        }
    }

    // Dibuja el eslabón en pantalla
    public void paint(Graphics g, Applet a){
        g.drawImage(img, x, y, a); // Dibuja la imagen en su posición actual
    }

    // Establece una nueva dirección de movimiento
    public void setDireccion(int direccion){
        this.direccion = direccion;
    }

    // Devuelve la dirección actual
    public int getDireccion(){
        return direccion;
    }
}
