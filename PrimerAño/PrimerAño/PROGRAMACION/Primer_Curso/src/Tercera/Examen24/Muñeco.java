/*
 * Clase para el muñeco (corredor)
 */
package Tercera.Examen24; // ? Ubicación del archivo dentro del paquete

import java.applet.Applet;   // ? Para el uso en Applet (método paint)
import java.awt.Event;       // ? Para detectar eventos de teclado
import java.awt.Graphics;    // ? Para dibujar imágenes
import java.awt.Image;       // ? Para cargar y usar imágenes
import java.awt.Rectangle;   // ? Heredamos para usar coordenadas y colisiones

public class Muñeco extends Rectangle { // ? Clase que representa al corredor, hereda de Rectangle
    private static final int ANCHO = 50; // ? Ancho del muñeco
    private static final int ALTO = 70;  // ? Alto del muñeco
    private static final int VELOCIDAD = 10; // ? Velocidad de movimiento horizontal
    
    private Image[] imagenes;  // ? Array con las imágenes del muñeco para animación
    private int frameActual;   // ? Índice de la imagen que se está mostrando
    private int contador;      // ? Contador para cambiar de frame
    private boolean impactado; // ? Indica si el muñeco ha sido impactado por una granada
    private boolean moviendose; // ? Indica si el muñeco se está moviendo en este ciclo

    public Muñeco(Image img1, Image img2, Image img3, Image img4, int posX, int posY) {
        super(posX, posY, ANCHO, ALTO); // ? Posición inicial y tamaño del muñeco
        
        imagenes = new Image[4]; // ? Array para almacenar las 4 imágenes del muñeco
        imagenes[0] = img1;
        imagenes[1] = img2;
        imagenes[2] = img3;
        imagenes[3] = img4;
        
        frameActual = 0;     // ? Comienza mostrando la primera imagen
        contador = 0;        // ? Contador para controlar la animación
        impactado = false;   // ? No ha sido golpeado al principio
        moviendose = false;  // ? Inicialmente está quieto
    }
    
    public boolean estaImpactado() { // ? Devuelve si el muñeco ha sido golpeado
        return impactado;
    }
    
    public void setImpactado(boolean impactado) { // ? Marca al muñeco como impactado
        this.impactado = impactado;
        if (impactado) {
            frameActual = 3; // ? Usa la imagen del muñeco muerto (muñeco4)
        }
    }
    
    public void mover(int tecla) { // ? Mueve al muñeco según la tecla pulsada
        if (impactado) {
            return; // ? Si ha sido impactado, no se puede mover
        }
        
        moviendose = true; // ? Señalamos que está en movimiento
        
        if (tecla == Event.LEFT) { // ? Movimiento a la izquierda
            x -= VELOCIDAD;
            if (x < 0) x = 0; // ? No permite salir por el borde izquierdo
        } else if (tecla == Event.RIGHT) { // ? Movimiento a la derecha
            x += VELOCIDAD;
            if (x > 840 - ANCHO) x = 840 - ANCHO; // ? No permite salir por el borde derecho
        }
    }
    
    public void update() { // ? Lógica para animación del muñeco
        if (impactado) {
            return; // ? Si ha sido golpeado, no se actualiza animación
        }

        if (moviendose) {
            contador++; // ? Aumentamos contador para controlar los frames
            if (contador >= 5) {
                contador = 0;
                frameActual = (frameActual + 1) % 3; // ? Cicla entre las 3 primeras imágenes
            }
            moviendose = false; // ? Solo se anima si se movió este ciclo
        } else {
            frameActual = 0; // ? Imagen por defecto cuando está quieto
        }
    }
    
    public void paint(Graphics g, Applet a) { // ? Dibuja el muñeco
        g.drawImage(imagenes[frameActual], x, y, width, height, a); // ? Muestra la imagen actual en pantalla
    }
}
