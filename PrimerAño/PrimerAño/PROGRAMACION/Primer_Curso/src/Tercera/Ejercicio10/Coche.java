package Tercera.Ejercicio10; // Define el paquete del proyecto

import java.applet.Applet;     // Para cargar imágenes y contexto gráfico
import java.awt.Graphics;      // Para dibujar elementos
import java.awt.Image;         // Para manipular imágenes
import java.awt.event.KeyEvent; // Para detectar teclas pulsadas

public class Coche { // Clase que representa el coche que se mueve

    int x = 100; // Posición horizontal inicial del coche
    int y = 100; // Posición vertical inicial del coche

    Image img;      // Imagen del coche
    Applet applet;  // Referencia al applet para cargar recursos y contexto gráfico

    Rueda rueda1, rueda2; // Dos ruedas asociadas al coche
    Pedal pedal1, pedal2; // Dos pedales decorativos

    boolean izquierda = false; // Indica si se está pulsando la flecha izquierda
    boolean derecha = false;   // Indica si se está pulsando la flecha derecha

    // Constructor del coche
    public Coche(Applet a){
        applet = a; // Guarda el contexto del applet

        // Carga la imagen del coche desde los recursos
        img = applet.getImage(applet.getDocumentBase(), "coche.png");

        // Crea dos ruedas en posiciones relativas al coche
        rueda1 = new Rueda(x + 10, y + 40, applet);
        rueda2 = new Rueda(x + 90, y + 40, applet);

        // Crea dos pedales (elementos decorativos) en posiciones relativas
        pedal1 = new Pedal(x + 20, y + 10, applet);
        pedal2 = new Pedal(x + 70, y + 10, applet);
    }

    // Método que actualiza la posición del coche y sus componentes
    public void update(){
        if (izquierda) x -= 5; // Si se pulsa izquierda, se mueve 5 píxeles a la izquierda
        if (derecha) x += 5;   // Si se pulsa derecha, se mueve 5 píxeles a la derecha

        // Actualiza la posición de las ruedas con respecto al coche
        rueda1.x = x + 10;
        rueda2.x = x + 90;

        // Actualiza también los pedales
        pedal1.x = x + 20;
        pedal2.x = x + 70;

        // Actualiza las ruedas para simular rotación
        rueda1.update();
        rueda2.update();
    }

    // Método que dibuja el coche y sus componentes
    public void paint(Graphics g){
        // Dibuja el coche
        g.drawImage(img, x, y, applet);

        // Dibuja las ruedas
        rueda1.paint(g);
        rueda2.paint(g);

        // Dibuja los pedales
        pedal1.paint(g);
        pedal2.paint(g);
    }

    // Método llamado cuando se pulsa una tecla
    public void keyPressed(KeyEvent e){
        if (e.getKeyCode() == KeyEvent.VK_LEFT) izquierda = true;   // Marca izquierda como activa
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) derecha = true;    // Marca derecha como activa
    }

    // Método llamado cuando se suelta una tecla
    public void keyReleased(KeyEvent e){
        if (e.getKeyCode() == KeyEvent.VK_LEFT) izquierda = false;  // Marca izquierda como inactiva
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) derecha = false;   // Marca derecha como inactiva
    }
}
