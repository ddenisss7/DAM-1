package ExamenEj2_DavidMaicas;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

/**
 CLASE, APPLET Y RUNNABLE PRINCIPAL. 
 LAS BASES: CREAR UN CÍRCULO CADA DOS SEGUNDOS QUE DESAPAREZCA CUANDO SE LE DAN 
 5 CLICKS. SI SE ACUMULAN HASTA 10, GAME OVER
 */
public class JuegoCirculos extends Applet implements Runnable {
    
    static final int ANCHO = 500;
    static final int ALTO = 400;
    static final int MAX_CIRCULOS = 10; // 10 CIRCULOS Y GAME OVER
    static final int CIRCULOS_VICTORIA = 20; // 20 CÍRCULOS ELIMINADOS PARA GANAR
    
    ArrayList<Circulo> circulos;    // CIRCULOS EN ACTIVO
    int circulosEliminados = 0;     // CIRCULOS ELIMINADOS
    boolean gameOver = false;       // UN BOOLEANO PARA SABER SI ESTÁ EN GAME OVER EL JUEGO
    boolean victoria = false;       // BOOLEANO PARA SABER SI EL JUGADOR HA GANADO
    
    // VARIABLES PARA LA ANIMACIÓN
    Thread animacion;               
    Image imagen;                   
    Graphics noseve;                
    long ultimoCirculo = 0;         
    
    // METODO INIT PARA INICIAR EL APPLET
    public void init() {
        
        this.setSize(ANCHO, ALTO);
        
        imagen = createImage(ANCHO, ALTO);
        noseve = imagen.getGraphics();
        
        // INICIAR LA LISTA DE CIRCULOS
        circulos = new ArrayList<>();
        
        // CREAR EL PRIMER CÍRCULO. SE CREA EN EL CENTRO.
        crearCirculo();
        
        ultimoCirculo = System.currentTimeMillis(); // DEVUELVE LA HORA DEL SISTEMA EN MILISEGUNDOS     
    }
    
    // MÉTODO START QUE INICIALIZA LA ANIMACIÓN
    public void start() {
        animacion = new Thread(this);
        animacion.start();
    }
    
    // UPDATE PARA EVITAR PARPADEO
    public void update(Graphics g) {
        paint(g);
    }
    
    // MÉTODO PAINT PARA PINTAR LOS ELEMENTOS DEL JUEGO
    public void paint(Graphics g) {
        // CON SETCOLOR VOY A PONER UN FONDO AZUL CLARO EN VEZ DE NEGRO QUE QUEDA MÁS CHULO PARA ESTE TIPO DE JUEGO. 
        
        noseve.setColor(new Color(220, 240, 255)); // SI QUISIERAMOS NEGRO COMO EN EL EJEMPLO PROYECTADO EN CLASE, SERÍA 0, 0, 0. BLANCO 255,255,255
        noseve.fillRect(0, 0, ANCHO, ALTO);
        
        // DIBUJAR TODOS LOS CÍRCULOS
        for (int i = 0; i < circulos.size(); i++) {
            circulos.get(i).dibujar(noseve);
        }
        
        // CONTADOR DE CÍRCULOS ANIMADOS
        noseve.setColor(Color.BLACK);
        noseve.setFont(new Font("Arial", Font.BOLD, 16));
        noseve.drawString("Círculos eliminados: " + circulosEliminados + "/" + CIRCULOS_VICTORIA, 10, 30);
        
        // MOSTRAR GAMEOVER EN CASO DE QUE HAYA 10 CÍRCULOS
        if (gameOver) {
            noseve.setColor(Color.RED);
            noseve.setFont(new Font("Arial", Font.BOLD, 30));
            noseve.drawString("¡GAME OVER!", ANCHO/2 - 100, ALTO/2);
            noseve.setFont(new Font("Arial", Font.PLAIN, 16));
            noseve.drawString("Círculos eliminados: " + circulosEliminados, ANCHO/2 - 85, ALTO/2 + 30);
        }
        
        if (victoria){
            noseve.setColor(Color.GREEN);
            noseve.setFont(new Font("Arial", Font.BOLD, 30));
            noseve.drawString("¡HAS GANADO! ENHORABUENA", ANCHO/2 - 200, ALTO/2);
            noseve.setFont(new Font("Arial", Font.PLAIN, 16));
            noseve.drawString("Círculos eliminados: " + circulosEliminados, ANCHO/2 - 85, ALTO/2 + 30);
        }
        
        
        g.drawImage(imagen, 0, 0, this);
    }
    
    // MÉTODO RUN
    public void run() {
        while (true) {
            if (!gameOver && !victoria) {
                // CADA 2 SEGUNDOS CREAR NUEVO CÍRCULO
                long tiempoActual = System.currentTimeMillis();
                if (tiempoActual - ultimoCirculo >= 2000) {
                    crearCirculo();
                    ultimoCirculo = tiempoActual;
                }
                
                // LOS CIRCULOS SE VAN MOVIENDO DE FORMA ALEATORIA
                for (Circulo circulo : circulos) {
                    circulo.mover(ANCHO, ALTO);
                }
                
                // SI HAY 10 GAME OVER
                if (circulos.size() >= MAX_CIRCULOS) {
                    gameOver = true;
                }
                
                // SI SE HAN ELIMINADO 20 CÍRCULOS, VICTORIA
                if (circulosEliminados >= CIRCULOS_VICTORIA) {
                    victoria = true;
                }
            }
            
            
            repaint();
            
         
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    // COMO EN EL OTRO EJERCICIO, MOUSEDOWN PARA CLICKS EN EL RATÓN
    public boolean mouseDown(Event e, int x, int y) {
        if (gameOver || victoria) {
            return true; 
        }
        
        for (int i = circulos.size() - 1; i >= 0; i--) {
            Circulo circulo = circulos.get(i);
            if (circulo.contienePunto(x, y)) {
                // SUBE EL NÚMERO POR CLICK Y COMPRUEBA SI LLEGA A 5
                if (circulo.incrementarNumero()) {
                    // SI LLEGA A 5 SE ELIMINA
                    circulos.remove(i);
                    circulosEliminados++;
                    
                    // Comprobar si hemos alcanzado la victoria
                    if (circulosEliminados >= CIRCULOS_VICTORIA) {
                        victoria = true;
                    }
                }
                return true; 
            }
        }
        
        return true;
    }
    
    // CREA UN CIRCULO NUEVO 
    private void crearCirculo() {
        
        int x = ANCHO / 2;
        int y = ALTO / 2;
        circulos.add(new Circulo(x, y));
    }
}