package Tercera.Ejercicio10; // Define el paquete del proyecto

import java.applet.Applet;     // Applet: contenedor gráfico para ejecutar el juego
import java.awt.Graphics;      // Graphics: para dibujar componentes en pantalla
import java.awt.Image;         // Image: para manejar imágenes
import java.awt.event.KeyEvent;    // KeyEvent: para manejar eventos del teclado
import java.awt.event.KeyListener; // KeyListener: para detectar teclas pulsadas

public class Juego extends Applet implements Runnable, KeyListener {
    // Clase principal del juego: hereda de Applet y usa hilos (Runnable) y teclado (KeyListener)

    Thread hilo; // Hilo principal del juego
    Image img; // Imagen general donde se dibujará todo
    Graphics noseve; // Buffer gráfico para evitar parpadeos (doble buffer)

    Fondo fondo; // Objeto que representa el fondo animado
    Coche coche; // Objeto principal del juego: el coche que se controla

    // Método de inicialización del juego (se ejecuta al inicio)
    public void init() {
        setSize(800, 400); // Establece el tamaño del applet
        this.addKeyListener(this); // Registra el KeyListener para captar teclas

        // Carga la imagen del fondo desde los recursos
        Image imgFondo = getImage(getDocumentBase(), "fondomario.jpg");
        fondo = new Fondo(imgFondo, this); // Crea el fondo

        coche = new Coche(this); // Crea el coche y le pasa el contexto del applet

        // Inicializa el buffer para evitar parpadeos
        img = createImage(getWidth(), getHeight());
        noseve = img.getGraphics();

        // Crea y arranca el hilo principal del juego
        hilo = new Thread(this);
        hilo.start();
    }

    // Método que se ejecuta constantemente en un hilo separado
    public void run() {
        while (true) {
            fondo.update();  // Actualiza la posición del fondo
            coche.update();  // Actualiza la posición del coche

            repaint(); // Llama a paint() para redibujar la pantalla

            try {
                Thread.sleep(20); // Pausa el hilo 20 milisegundos (50 FPS)
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Método que dibuja todo en pantalla
    public void paint(Graphics g) {
        fondo.paint(noseve); // Dibuja el fondo en el buffer
        coche.paint(noseve); // Dibuja el coche en el buffer
        g.drawImage(img, 0, 0, this); // Muestra el buffer completo en pantalla
    }

    // Redibuja la pantalla (obligatorio cuando se usa double buffering)
    public void update(Graphics g) {
        paint(g); // Simplemente llama a paint para redibujar
    }

    // EVENTOS DE TECLADO

    // Se llama cuando una tecla es presionada
    public void keyPressed(KeyEvent e) {
        coche.keyPressed(e); // Pasa el evento al coche
    }

    // Se llama cuando una tecla es soltada
    public void keyReleased(KeyEvent e) {
        coche.keyReleased(e); // Pasa el evento al coche
    }

    // No se usa, pero es obligatorio implementarlo
    public void keyTyped(KeyEvent e) {}
}
