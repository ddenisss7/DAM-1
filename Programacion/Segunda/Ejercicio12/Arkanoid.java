package Segunda.Ejercicio12;


import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

public class Arkanoid extends Applet implements Runnable{
    
    public static final int FILAS = 5;
    public static final int COLUMNAS = 10;
    public static final int IZQUIERDA = 0;
    public static final int DERECHA = 1;
    
    Thread animacion;
    Graphics noseve;
    Image imagen;
    ArrayList<Ladrillo> ladrillos;
    Raqueta raqueta; //Raqueta es la clase, raqueta el objeto
    Pelota pelota;

    @Override
    //init = al cargar
    public void init() {
        Color colores[] = {Color.CYAN, Color.YELLOW, Color.GREEN, Color.MAGENTA, Color.ORANGE};
        ladrillos = new ArrayList<Ladrillo>();
        for(int i = 0; i < FILAS; i++)
            for(int j = 0; j < COLUMNAS; j++)
                ladrillos.add(new Ladrillo(colores[i], ((Ladrillo.ANCHURA + 2) * j) + 1, ((Ladrillo.ALTURA + 2) * i) + 10));
        
        raqueta = new Raqueta();
        pelota = new Pelota();  //instanciamos objetos
        imagen = this.createImage(300, 300);
        noseve = imagen.getGraphics();
        this.setSize(300,300);
    }

    @Override
    public void start() {
        animacion = new Thread(this);
        animacion.start(); //el que llama al metodo run()
        
    }
    
    public void update(Graphics g){
        paint(g);
    }
   
    
    public void paint(Graphics g){
        noseve.setColor(Color.BLACK);
        noseve.fillRect(0, 0, 300, 310);
        for(int i = 0; i < ladrillos.size(); i++)
            ladrillos.get(i).paint(noseve);
        raqueta.paint(noseve); //pintamos objetos
        pelota.paint(noseve);
        
        g.drawImage(imagen, 0, 0, this);    
    }
    
      @Override
    public void run() {
        do{ 
           
            for(int i = 0; i < ladrillos.size(); i++)
                if(ladrillos.get(i).intersects(pelota)){
                    pelota.velY = - pelota.velY;
                    ladrillos.remove(i);
                    break;
                }    
            
            
            pelota.update(raqueta);    //llamamos al objeto para que se mueva
            
            
            
            repaint();
            try{
                Thread.sleep(10); //velocidad
            } catch(InterruptedException e){}
        } while(true);
    }
   
    public boolean keyDown(Event e, int tecla){
        if(tecla == 1006)
            raqueta.setX(IZQUIERDA);
        
        if(tecla == 1007)
            raqueta.setX(DERECHA);
        return true;
    }
}

    

