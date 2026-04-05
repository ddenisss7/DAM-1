/*
 * Clase para las naves que se mueven por la parte superior
 */
package Tercera.Examen24; // ? Define el paquete donde se encuentra la clase

import java.applet.Applet;   // ? Necesario para el método paint que usa Applet como contexto
import java.awt.Graphics;    // ? Permite dibujar gráficos
import java.awt.Image;       // ? Clase para representar imágenes
import java.awt.Rectangle;   // ? Heredamos para tener posición, tamaño y colisiones

public class Nave extends Rectangle { // ? Clase Nave hereda de Rectangle (posición y tamaño)
    private static final int ANCHO = 40;  // ? Ancho de cada nave
    private static final int ALTO = 30;   // ? Alto de cada nave
    private static final int VELOCIDAD = 5; // ? Velocidad de movimiento horizontal
    
    private Image imagen;   // ? Imagen visual de la nave
    private int direccion;  // ? Dirección de movimiento: 1 = derecha, -1 = izquierda

    public Nave(Image img, int posX, int posY) { // ? Constructor que recibe imagen y posición inicial
        super(posX, posY, ANCHO, ALTO); // ? Inicializa la posición y tamaño del Rectangle
        imagen = img;
        direccion = 1; // ? Las naves empiezan moviéndose hacia la derecha
    }
    
    public void update() { // ? Lógica de movimiento horizontal
        x += VELOCIDAD * direccion; // ? Avanza en la dirección actual
        
        // ? Cambia de dirección si toca los bordes laterales
        if (x <= 0) {
            x = 0;           // ? Corrige posición para no salir de pantalla
            direccion = 1;   // ? Rebota hacia la derecha
        } else if (x >= 840 - ANCHO) {
            x = 840 - ANCHO; // ? Corrige para no salirse por la derecha
            direccion = -1;  // ? Rebota hacia la izquierda
        }
    }
    
    public void paint(Graphics g, Applet a) { // ? Dibuja la nave
        g.drawImage(imagen, x, y, width, height, a); // ? Pinta la nave en su posición actual
    }
}
