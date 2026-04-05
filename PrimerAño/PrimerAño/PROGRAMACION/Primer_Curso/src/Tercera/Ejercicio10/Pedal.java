package Tercera.Ejercicio10; // Define el paquete al que pertenece la clase

import java.applet.Applet;     // Necesario para obtener la imagen desde el applet
import java.awt.Graphics;      // Permite dibujar la imagen en pantalla
import java.awt.Image;         // Manejo de imágenes

public class Pedal { // Clase que representa un pedal del coche

    int x, y;         // Coordenadas del pedal en pantalla
    Image img;        // Imagen del pedal
    Applet applet;    // Referencia al applet (para cargar imagen y contexto)

    // Constructor: recibe coordenadas y contexto del applet
    public Pedal(int x, int y, Applet a){
        this.x = x;       // Asigna la posición horizontal
        this.y = y;       // Asigna la posición vertical
        applet = a;       // Guarda el applet

        // Carga la imagen del pedal desde los recursos
        img = applet.getImage(applet.getDocumentBase(), "pedal.png");
    }

    // Método que dibuja el pedal en pantalla
    public void paint(Graphics g){
        g.drawImage(img, x, y, applet); // Dibuja la imagen del pedal en las coordenadas indicadas
    }
}
