/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Segunda.Ejercicio17;


import java.awt.Color;
import java.awt.Graphics;

public class Rectangulo {
    // Constantes de dirección
    public static final int ARRIBA = 0;
    public static final int ABAJO = 1;
    public static final int IZQUIERDA = 2;
    public static final int DERECHA = 3;
    
    // Variables de posición y dimensiones
    int posXInicial;
    int posYInicial;
    int posX, posY, ancho, alto;
    Color color;
    int direccion;
    
    // Variables para el salto
    private boolean estaSaltando;
    private int velocidadSalto;
    private static final int GRAVEDAD = 1;
    private static final int FUERZA_SALTO = -15;
    
    public Rectangulo(Color color, int posX, int posY, int ancho, int alto) {
        this.color = color;
        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
        this.direccion = DERECHA;
        posXInicial = posX;
        posYInicial = posY;
        
        // Inicialización de variables de salto
        this.estaSaltando = false;
        this.velocidadSalto = 0;
    }
    
    public void paint(Graphics g) {
        g.setColor(color);
        g.fillRect(posX, posY, ancho, alto);
    }
    
    public void update() {
        // Si es el dinosaurio y está saltando
        if (estaSaltando) {
            // Aplicar gravedad
            velocidadSalto += GRAVEDAD;
            posY += velocidadSalto;
            
            // Verificar si ha llegado al suelo
            if (posY >= posYInicial) {
                posY = posYInicial;
                estaSaltando = false;
                velocidadSalto = 0;
            }
        }
        // Para obstáculos u otros elementos que se mueven horizontalmente
        else if (direccion == IZQUIERDA) {
            posX -= 5; // Velocidad de movimiento del obstáculo
        }
    }
    
    public void saltar() {
        if (!estaSaltando && posY >= posYInicial) {
            estaSaltando = true;
            velocidadSalto = FUERZA_SALTO;
        }
    }
    
    // Método para detectar colisiones
    public boolean colisionaCon(Rectangulo otro) {
        return this.posX < otro.posX + otro.ancho &&
               this.posX + this.ancho > otro.posX &&
               this.posY < otro.posY + otro.alto &&
               this.posY + this.alto > otro.posY;
    }
    
    // Getters y setters necesarios
    public int getPosX() { return posX; }
    public int getPosY() { return posY; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
    public boolean getEstaSaltando() { return estaSaltando; }
}