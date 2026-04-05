package Tercera.Ejercicio09; // Define el paquete donde se encuentra esta clase

import java.applet.Applet;     // Applet para crear el juego en un entorno gráfico
import java.awt.Graphics;      // Para dibujar imágenes en pantalla
import java.awt.Image;         // Para manejar imágenes
import java.awt.event.KeyEvent;    // Para detectar teclas
import java.awt.event.KeyListener; // Para gestionar eventos del teclado

public class Snake extends Applet implements Runnable, KeyListener {
    // Clase principal del juego Snake, implementa hilos y detección de teclado

    Thread hilo;          // Hilo de ejecución principal
    Image img;            // Imagen de fondo (para doble buffering)
    Graphics noseve;      // Objeto gráfico donde se dibuja antes de mostrar en pantalla

    Image imgEslabon;     // Imagen de los eslabones de la serpiente
    Image imgManzana;     // Imagen de la manzana

    Serpiente serpiente;  // Objeto serpiente
    int xManzana = 400;   // Coordenada X fija de la manzana
    int yManzana = 200;   // Coordenada Y fija de la manzana

    // Método de inicialización del applet
    public void init() {
        setSize(800, 600); // Tamaño de la pantalla

        this.addKeyListener(this); // Añade el detector de teclado al applet

        // Carga imágenes
        imgEslabon = getImage(getDocumentBase(), "casilla.png");   // Imagen del cuerpo de la serpiente
        imgManzana = getImage(getDocumentBase(), "manzana.png");   // Imagen de la manzana

        serpiente = new Serpiente(imgEslabon); // Crea la serpiente con la imagen cargada

        // Inicializa doble buffer
        img = createImage(getWidth(), getHeight());
        noseve = img.getGraphics();

        // Arranca el hilo principal del juego
        hilo = new Thread(this);
        hilo.start();
    }

    // Bucle principal del juego
    public void run() {
        while (true) {
            serpiente.update(); // Actualiza la posición de la serpiente

            // Detecta si la cabeza de la serpiente ha tocado la manzana
            if (serpiente.primerEslabon().x == xManzana &&
                serpiente.primerEslabon().y == yManzana) {
                serpiente.anadir(imgEslabon); // Añade un nuevo eslabón
                xManzana = (int) (Math.random() * 20) * 20; // Nueva posición aleatoria en X (múltiplo de 20)
                yManzana = (int) (Math.random() * 20) * 20; // Nueva posición aleatoria en Y
            }

            repaint(); // Vuelve a dibujar la pantalla

            try {
                Thread.sleep(100); // Espera 100 ms entre cada fotograma (10 FPS)
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Dibuja todos los elementos del juego
    public void paint(Graphics g) {
        // Dibuja fondo negro
        noseve.fillRect(0, 0, getWidth(), getHeight());

        // Dibuja la manzana
        noseve.drawImage(imgManzana, xManzana, yManzana, this);

        // Dibuja la serpiente
        serpiente.paint(noseve, this);

        // Muestra todo en pantalla
        g.drawImage(img, 0, 0, this);
    }

    // Redibuja usando doble buffering
    public void update(Graphics g) {
        paint(g);
    }

    // EVENTOS DE TECLADO

    // Cuando se pulsa una tecla
    public void keyPressed(KeyEvent e) {
        serpiente.mover(e.getKeyCode()); // Cambia la dirección de la serpiente
    }

    public void keyReleased(KeyEvent e) {} // No se usa

    public void keyTyped(KeyEvent e) {}    // No se usa
}
