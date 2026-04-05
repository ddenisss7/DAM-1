
/*CLASE PRINCIPAL O MAIN DEL JUEGO. EJECUTAR ESTA*/

package ExamenEj1_DavidMaicas;


import java.applet.Applet;      
import java.awt.Color;          
import java.awt.Event;          
import java.awt.Graphics;       
import java.awt.Image;          
import java.util.ArrayList;     

/*
CREO LA CLASE PRINCIPAL DEL JUEGO 
EXTENDIENDO APPLET Y METIENDO RUNNABLE PARA PODER USAR HILOS Y ANIMACIONES
*/

public class JuegoNaves extends Applet implements Runnable {
    
    // DIMENSIONES DEL JUEGO (IR PROBANDO)
    static final int ANCHO = 500;  
    static final int ALTO = 400;   
    
    // ELEMENTOS
    Nave[] naves;                  // 4 NAVES
    Ametralladora[] ametralladoras; // 4 AMETRALLADORAS
    ArrayList<Bala> balas;         
    
    // ANIMACIONES
    Thread animacion;              
    Image imagen;                  
    Graphics noseve;               
    
    // COLORES DE LAS NAVES Y LAS AMETRALLADORAS. POR ALGUN MOTIVO EL VIOLETA NO ME DEJA PONERLO ASÍ QUE LO METO COMO Color.GRAY
    Color[] COLORES = {Color.ORANGE, Color.BLUE, Color.YELLOW, Color.GRAY};
    
    
    // METER MÉTODO INIT PARA INICIALIZAR TODOS LOS ELEMENTOS DEL JUEGO 
    public void init() {
        
        this.setSize(ANCHO, ALTO);
        
        imagen = createImage(ANCHO, ALTO);
        noseve = imagen.getGraphics();
        
        // INICIAR EL ARRAY DE LAS 4 NAVES
        naves = new Nave[4];
        for (int i = 0; i < 4; i++) {
            naves[i] = new Nave(50, 50 + i * 60, COLORES[i]);
        }
        
        // INICIAR EL ARRAY DE 4 AMETRALLADORAS
        ametralladoras = new Ametralladora[4];
        for (int i = 0; i < 4; i++) {
            ametralladoras[i] = new Ametralladora(60 + i * 120, ALTO - 50, COLORES[i]);
        }
        
        // BALAS
        balas = new ArrayList<>();
    }
    
    public void start() {
        animacion = new Thread(this);
        animacion.start(); // INICIA EL RUN
    }
    
    
    // MÉTODO UPDATE PARA EVITAR PARPADEO
    public void update(Graphics g) {
        paint(g);
    }
    
    /**
    METEMOS PAINT PARA DIBUJAR TODOS LOS ELEMENTOS DEL JUEGO
     */
    public void paint(Graphics g) {
        noseve.setColor(Color.BLACK);
        noseve.fillRect(0, 0, ANCHO, ALTO);
        
        // DIBUJO DE NAVES
        for (int i = 0; i < naves.length; i++) {
            naves[i].dibujar(noseve);
        }
        
        // DIBUJO DE AMETRALLADORAS
        for (int i = 0; i < ametralladoras.length; i++) {
            ametralladoras[i].dibujar(noseve);
        }
        
        // DIBUJO DE BALAS
        for (int i = 0; i < balas.size(); i++) {
            balas.get(i).dibujar(noseve);
        }
        
        // CREAR UN STRING CON INSTRUCCIONES (AUNQUE EL JUEGO SEA MÁS SIMPLE QUE UNA PIEDRA)
        noseve.setColor(Color.WHITE);
        noseve.drawString("Haz clic en una ametralladora para disparar", 10, 20);
        
        g.drawImage(imagen, 0, 0, this);
    }
    
    /**
     MÉTODO RUN QUE SE EJECUTA AL LLAMAR A START()
     */
    public void run() {
        while (true) {
            // ACTUALIZA LA POSICIÓN DE LAS NAVES
            for (int i = 0; i < naves.length; i++) {
                naves[i].mover(ANCHO);
            }
            
            // ACTUALIZA POSICIÓN DE BALAS 
            for (int i = 0; i < balas.size(); i++) {
                Bala bala = balas.get(i);
                bala.mover();  
                
                // ELIMINA LA BALA AL SALIR POR LA PARTE SUPERIOR
                if (bala.y < 0) {
                    balas.remove(i);
                    i--;  
                    continue;  
                }
                
                // COMPRUEBA COLISIONES CON LAS NAVES
                for (int j = 0; j < naves.length; j++) {
                    Nave nave = naves[j];
                    
                    if (colision(bala, nave) && bala.color.equals(nave.color)) {
                        nave.aumentarTamano();  
                        balas.remove(i);        
                        i--;                    
                        break;                 
                    }
                }
            }
            
            // REPINTA LA PANTALLA CON NUEVOS ESTADOS
            repaint();
            
            // CONTROLAR LA VELOCIDAD DE LA ANIMACIÓN, LA PAUSO 30 MILISEG
            try {
                Thread.sleep(30);  
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     CUANDO EL USUARIO HAGA CLICK SE DISPARA UN PROYECTIL O BALA
     */
    public boolean mouseDown(Event e, int x, int y) {
        for (int i = 0; i < ametralladoras.length; i++) {
            Ametralladora a = ametralladoras[i];
            if (x >= a.x && x <= a.x + a.ancho && y >= a.y && y <= a.y + a.alto) {
                // CREAR UNA BALA DENTRO DE LA AMETRALLADORA SI EL CLICK FUE HECHO DENTRO DE ESTA
                balas.add(new Bala(a.x + a.ancho / 2, a.y, a.color));
                return true;  
            }
        }
        return true;  
    }
    
    /**
     DETECTAR SI HAY COLISIÓN
     */
    boolean colision(Bala bala, Nave nave) {
        return bala.x + bala.ancho > nave.x &&    
               bala.x < nave.x + nave.ancho &&    
               bala.y + bala.alto > nave.y &&     
               bala.y < nave.y + nave.alto;       
    }
}