/*
 
 */
package Tercera.Ejercicio07;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;

public class Memory extends Applet implements Runnable{
    public static final int TIEMPO = 1000;
    public static final int NUMDONUTS = 8;
    public static final int TAM = 4;
    Image imagen;
    Graphics noseve;
    Image imagenes[];
    Image reverso;
    Casilla casillas[][];
    Casilla cuno, cdos;
    int cuentaSegundos = 0;
    int temporal = 0;
    Thread animacion;
    
    public void init() {
        imagen = this.createImage(420, 420);
        noseve = imagen.getGraphics();
        
        reverso = getImage(getCodeBase(), "Tercera/Ejercicio07/donutsMatch/reverso.png" );
        
        imagenes = new Image[NUMDONUTS];
        for(int i=0; i < NUMDONUTS; i++)
            imagenes[i] = getImage(getCodeBase(), "Tercera/Ejercicio07/donutsMatch/img" + (i+1) + ".png" ); 
        
        casillas = new Casilla[TAM][TAM];
        for(int i=0; i < TAM; i++)
            for(int j=0; j < TAM; j++)
                casillas[i][j] = new Casilla(reverso, imagenes[((i*TAM)+j)%(TAM*2)], 10 + (j*Casilla.DIM), 10 + (i*Casilla.DIM));
        
        
        desordenar();
        
        this.setSize(420, 420);
    }

    private void desordenar() {
        for(int i=0; i < 25; i++){
            int aleatorio1 = (int)(Math.random()*(TAM*TAM));
            int aleatorio2 = (int)(Math.random()*(TAM*TAM));

            Image auxiliar = casillas[aleatorio1/TAM][aleatorio1%TAM].getDonut();
            casillas[aleatorio1/TAM][aleatorio1%TAM].setDonut(casillas[aleatorio2/TAM][aleatorio2%TAM].getDonut());
            casillas[aleatorio2/TAM][aleatorio2%TAM].setDonut(auxiliar);
        }
    }

    public void update(Graphics g) {
        paint(g);
    }
    
    public void start(){
        animacion = new Thread(this);
        animacion.start();
    }
    
    public void paint(Graphics g){
        noseve.setColor(Color.BLACK);
        noseve.fillRect(0, 0, 420, 420);
        
        for(int i=0; i < TAM; i++)
            for(int j=0; j < TAM; j++)
                casillas[i][j].paint(noseve, this);
        
        g.drawImage(imagen, 0, 0, this);
    }
    
    public int cuantos(){
        int num = 0;
        if(cuno != null)
            num++;
        if(cdos != null)
            num++;
        return num;
    }
    
    public boolean mouseDown(Event ev, int x, int y){
        for(int i=0; i < TAM; i++)
            for(int j=0; j < TAM; j++)
                if(casillas[i][j].contains(x, y)){
                    casillas[i][j].setDescubierta(true);
                    switch(cuantos()){
                        case 0:
                            cuno = casillas[i][j];
                            break;
                        case 1:
                            cdos = casillas[i][j];
                            if(cuno.getDonut() == cdos.getDonut()){
                                cuno = cdos = null;
                            }else{
                                temporal = cuentaSegundos;
                            }
                    }
                    repaint();        
                }
        return true;
    }

    public void run() {
        do{
            
            cuentaSegundos++;
            
            if ((temporal != 0) && (cuentaSegundos-temporal == 3)){
                cuno.setDescubierta(false);
                cdos.setDescubierta(false);
                cuno = cdos = null;
                repaint();
            }
           
            try{
                Thread.sleep(TIEMPO);
            }catch(InterruptedException e){}
        }while(true);
    }
}