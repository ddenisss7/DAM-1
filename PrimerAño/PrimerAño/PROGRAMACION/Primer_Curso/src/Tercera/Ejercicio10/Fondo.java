package Tercera.Ejercicio10; // Define el paquete donde se encuentra la clase

import java.applet.Applet;   // Importa la clase Applet para manipular el entorno gráfico
import java.awt.Graphics;    // Permite dibujar en la pantalla
import java.awt.Image;       // Maneja objetos de tipo imagen

public class Fondo { // Clase que representa el fondo del juego

    Image img; // Imagen del fondo que se moverá
    int posX = 0; // Posición horizontal del fondo para el desplazamiento
    Applet applet; // Referencia al Applet para conocer su tamaño

    // Constructor que recibe la imagen del fondo y el applet
    public Fondo(Image imagen, Applet a){
        img = imagen;   // Asigna la imagen del fondo
        applet = a;     // Guarda el contexto del applet
    }

    // Método que actualiza la posición del fondo para simular movimiento
    public void update(){
        posX -= 5; // Desplaza la imagen 5 píxeles a la izquierda
        if(posX < -applet.getWidth()) posX = 0; // Si se ha desplazado toda la imagen, reinicia
    }

    // Método que dibuja el fondo en pantalla
    public void paint(Graphics g){
        // Dibuja la imagen del fondo en la posición actual
        g.drawImage(img, posX, 0, applet.getWidth(), applet.getHeight(), applet);
        // Dibuja otra imagen justo a continuación para crear efecto de bucle continuo
        g.drawImage(img, posX + applet.getWidth(), 0, applet.getWidth(), applet.getHeight(), applet);
    }
}
