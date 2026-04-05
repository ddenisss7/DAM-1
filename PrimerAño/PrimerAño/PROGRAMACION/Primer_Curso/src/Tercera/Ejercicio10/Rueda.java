package Tercera.Ejercicio10; // Define el paquete donde está esta clase

import java.applet.Applet;     // Para cargar imágenes desde el applet
import java.awt.Graphics;      // Para dibujar en pantalla
import java.awt.Image;         // Para manejar imágenes

public class Rueda { // Clase que representa una rueda del coche

    int x, y;       // Coordenadas donde se dibuja la rueda
    int rotacion = 0; // Valor que simula la rotación (en este caso se usa como contador)
    Image img;      // Imagen de la rueda
    Applet applet;  // Referencia al applet, necesario para cargar imagen y dibujar

    // Constructor: recibe posición inicial y applet
    public Rueda(int x, int y, Applet a){
        this.x = x;         // Posición horizontal
        this.y = y;         // Posición vertical
        applet = a;         // Guarda el applet

        // Carga la imagen de la rueda desde los recursos
        img = applet.getImage(applet.getDocumentBase(), "rueda.png");
    }

    // Método que simula el movimiento de rotación de la rueda
    public void update(){
        rotacion += 5; // Aumenta el valor de rotación (solo decorativo, no gira realmente)
    }

    // Método que dibuja la rueda en pantalla
    public void paint(Graphics g){
        g.drawImage(img, x, y, applet); // Dibuja la imagen de la rueda en la posición actual
    }
}
