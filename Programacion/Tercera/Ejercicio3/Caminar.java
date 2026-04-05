package Tercera.Ejercicio3;
import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;

public class Caminar extends Applet implements Runnable{
    
    public static final int FILAS = 3;
    public static final int COLUMNAS = 4;
    public static final int TIEMPO = 70;
    Thread animacion;
    Graphics noseve;
    Image imagen;
    Image[][] fotogramas;
    DibujoAnimado da;
    int indice = 0;

    @Override
    public void init() {
        fotogramas = new Image [FILAS][COLUMNAS];
        String lugares[] = {"Guerrero/g", "Hampon/h", "Vaquero/v"};
        for(int i=0; i < FILAS; i++)
            for(int j=0; j < COLUMNAS; j++)
                fotogramas[i][j] = getImage(getCodeBase(), "Tercera/Ejercicio3/" + lugares[i] + (j+1) + ".gif");
        da = new DibujoAnimado(fotogramas[indice]);//pones al muñequito que quieras
        imagen = this.createImage(300, 300);
        noseve = imagen.getGraphics();
        this.setSize(300, 300);
    }

    @Override
    public void start() {
        animacion = new Thread(this);
        animacion.start(); //llama al método run()
    }

    public void update(Graphics g){
        paint(g);
    }

    public void paint(Graphics g){
        noseve.setColor(Color.BLACK);
        noseve.fillRect(0, 0 , 300, 300);
        da.paint(noseve, this);

        
        g.drawImage(imagen, 0, 0, this);
    }

  @Override
    public void run() {
        do {
            da.update();
            repaint(); 
            
            try {
                Thread.sleep(TIEMPO); // Pausa el hilo 35 milisegundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
        } while (true); // El bucle se repite infinitamente
    }
 public boolean keyDown(Event e, int tecla){
    switch(tecla){
        //g
        case 103:
        case 71:
            da.setImagenes(fotogramas[0]);
            break;
        //h    
        case 104:
        case 72:
            da.setImagenes(fotogramas[1]);
            break;
        //v    
        case 118:
        case 86:
            da.setImagenes(fotogramas[2]);
    }
    return true;
}
}