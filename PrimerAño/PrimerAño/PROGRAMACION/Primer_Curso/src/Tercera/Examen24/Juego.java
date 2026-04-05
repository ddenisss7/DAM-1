/*
 * Clase principal del juego
 */
package Tercera.Examen24; // ? Paquete donde vive nuestro juego

import java.applet.Applet;      // ? Permite que esta clase sea un Applet (vieja escuela)
import java.awt.Color;          // ? Para cambiar colores de fondo y texto
import java.awt.Event;          // ? Captura de eventos del teclado
import java.awt.Font;           // ? Tipografías para mostrar texto
import java.awt.Graphics;       // ? Para dibujar en pantalla
import java.awt.Image;          // ? Imágenes usadas en el juego
import java.util.ArrayList;     // ? Listas dinámicas para naves y granadas

public class Juego extends Applet implements Runnable { // ? Clase Applet y ejecuta un hilo (Runnable)
    public static final int TIEMPO = 100; // ? Tiempo entre cada frame en milisegundos
    Thread animacion; // ? Hilo principal de animación del juego
    Image imagen;     // ? Doble buffer: imagen en memoria para evitar parpadeo
    Graphics noseve;  // ? Objeto gráfico asociado al buffer (donde se dibuja todo)
    
    // ? Recursos visuales
    Image imgNave;
    Image imgMuneco1, imgMuneco2, imgMuneco3, imgMuneco4;
    Image imgGranada;
    
    // ? Colecciones de enemigos y proyectiles
    ArrayList<Nave> naves;
    ArrayList<Granada> granadas;
    Muñeco corredor; // ? El jugador

    boolean juegoTerminado = false; // ? Marca si el jugador ha perdido

    public void init() {
        // ? Configuración del doble buffer
        imagen = this.createImage(840, 700); // ? Crea una imagen de fondo con las dimensiones del juego
        noseve = imagen.getGraphics();       // ? Obtenemos el "pincel" para dibujar en esa imagen
        
        // ? Carga de imágenes
        imgNave = getImage(getCodeBase(), "Tercera/Examen24/imagenesprogramacion2024/nave.png");
        imgMuneco1 = getImage(getCodeBase(), "Tercera/Examen24/imagenesprogramacion2024/muñeco1.png");
        imgMuneco2 = getImage(getCodeBase(), "Tercera/Examen24/imagenesprogramacion2024/muñeco2.png");
        imgMuneco3 = getImage(getCodeBase(), "Tercera/Examen24/imagenesprogramacion2024/muñeco3.png");
        imgMuneco4 = getImage(getCodeBase(), "Tercera/Examen24/imagenesprogramacion2024/muñeco4.png");
        imgGranada = getImage(getCodeBase(), "Tercera/Examen24/imagenesprogramacion2024/granada.png");
        
        // ? Inicialización de colecciones
        naves = new ArrayList<Nave>();
        granadas = new ArrayList<Granada>();
        
        // ? Crear 10 naves con posición aleatoria arriba
        for (int i = 0; i < 10; i++) {
            int posX = (int)(Math.random() * 700);       // ? X aleatoria
            int posY = (int)(Math.random() * 100) + 50;   // ? Y en la parte alta de la pantalla
            naves.add(new Nave(imgNave, posX, posY));
        }
        
        // ? Crear al jugador en el centro inferior
        corredor = new Muñeco(imgMuneco1, imgMuneco2, imgMuneco3, imgMuneco4, 400, 600);
        
        // ? Tamaño del applet
        this.setSize(840, 700);
    }

    public void start() {
        // ? Comienza el hilo de animación
        animacion = new Thread(this);
        animacion.start();
    }

    public void update(Graphics g) {
        paint(g); // ? Redirige update a paint para mantener el doble buffer
    }

    public void paint(Graphics g) {
        // ? Limpiar el fondo
        noseve.setColor(Color.white);
        noseve.fillRect(0, 0, 840, 700);
        
        // ? Dibujar naves
        for (Nave nave : naves) {
            nave.paint(noseve, this);
        }
        
        // ? Dibujar granadas activas
        for (Granada granada : granadas) {
            if (granada.isActiva()) {
                granada.paint(noseve, this);
            }
        }

        // ? Dibujar al jugador
        corredor.paint(noseve, this);
        
        // ? Mostrar mensaje de muerte si ha terminado
        if (juegoTerminado) {
            noseve.setColor(Color.red);
            noseve.setFont(new Font("Arial", Font.BOLD, 48));
            noseve.drawString("DEAD", 340, 350);
        }
        
        // ? Mostrar el buffer en pantalla
        g.drawImage(imagen, 0, 0, this);
    }

    public boolean keyDown(Event e, int tecla) {
        // ? Mueve al jugador con las flechas izquierda/derecha
        if (tecla == Event.LEFT || tecla == Event.RIGHT) {
            corredor.mover(tecla);
        }
        return true;
    }

    public void run() {
        do {
            // ? Actualizamos naves y lanzan granadas con probabilidad
            for (Nave nave : naves) {
                nave.update();

                if (!juegoTerminado && Math.random() < 0.01) { // ? 1% de probabilidad de disparo
                    granadas.add(new Granada(imgGranada, nave.x + nave.width/2, nave.y + nave.height));
                }
            }

            // ? Actualizamos las granadas
            ArrayList<Granada> granadasAEliminar = new ArrayList<Granada>();
            for (Granada granada : granadas) {
                if (granada.isActiva()) {
                    granada.update();

                    if (granada.y > 700) { // ? Sale de la pantalla
                        granadasAEliminar.add(granada);
                    }

                    // ? Colisión con el jugador
                    if (!juegoTerminado && corredor != null && !corredor.estaImpactado() && granada.intersects(corredor)) {
                        corredor.setImpactado(true);    // ? El jugador ha sido alcanzado
                        granada.setActiva(false);       // ? Desactivamos la granada
                        granadasAEliminar.add(granada); // ? Se elimina también
                        juegoTerminado = true;          // ? Fin del juego
                    }
                }
            }

            granadas.removeAll(granadasAEliminar); // ? Quitamos granadas fuera de pantalla o colisionadas

            if (!juegoTerminado && corredor != null) {
                corredor.update(); // ? Actualizamos al muñeco si está vivo
            }

            repaint(); // ? Redibuja el juego con el nuevo estado

            try {
                Thread.sleep(TIEMPO); // ? Espera entre fotogramas
            } catch (InterruptedException e) {}
        } while (true); // ? Bucle infinito del juego
    }
}
