/*
 * Clase para las granadas
 */
package Tercera.Examen24; // ? Define el paquete donde se encuentra esta clase

import java.applet.Applet; // ? Importa la clase Applet para usarla en el método paint
import java.awt.Graphics;  // ? Permite dibujar gráficos
import java.awt.Image;     // ? Clase para representar imágenes
import java.awt.Rectangle; // ? Usamos Rectangle como base para la posición y tamaño

public class Granada extends Rectangle { // ? Granada es un tipo de rectángulo con comportamiento adicional
    private static final int TAMAÑO = 20;     // ? Tamaño constante de la granada (ancho y alto)
    private static final int VELOCIDAD_Y = 7; // ? Velocidad vertical de caída de la granada
    
    private Image imagen;   // ? Imagen gráfica de la granada
    private boolean activa; // ? Indica si la granada está activa (visible y en movimiento)
    
    public Granada(Image img, int posX, int posY) { // ? Constructor que recibe imagen y posición inicial
        super(posX, posY, TAMAÑO, TAMAÑO); // ? Llama al constructor de Rectangle
        imagen = img;
        activa = true; // ? Al crearse, la granada está activa
    }
    
    public boolean isActiva() { // ? Devuelve si la granada está activa
        return activa;
    }
    
    public void setActiva(boolean activa) { // ? Permite activar o desactivar la granada
        this.activa = activa;
    }
    
    public void update() { // ? Actualiza la posición de la granada
        if (activa) {
            y += VELOCIDAD_Y; // ? Si está activa, cae hacia abajo sumando velocidad al eje Y
        }
    }
    
    public void paint(Graphics g, Applet a) { // ? Dibuja la granada si está activa
        if (activa) {
            g.drawImage(imagen, x, y, width, height, a); // ? Dibuja la imagen en la posición actual
        }
    }
}
