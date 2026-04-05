/*
 METODO PRINCIPAL EJECUTABLE
 */
package Examen3ev_DavidMaicasValero;

import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Juego extends Applet implements MouseListener, MouseMotionListener {
    GrupoPiezas grupo;
    Pieza seleccionada;
    int offsetX, offsetY;
    Timer timer;
    
    
    private Image bufferImage;
    private Graphics bufferGraphics;

    public void init() {
        setSize(440, 630); 
        grupo = new GrupoPiezas();
        grupo.inicializar();
        addMouseListener(this);
        addMouseMotionListener(this);
        
        
        bufferImage = createImage(getWidth(), getHeight());
        bufferGraphics = bufferImage.getGraphics();

        // Cada diez segundos se va a ejecutar el timer.
        timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                grupo.subirFila();
                grupo.cargarFila();
                repaint();
            }
        }, 10000, 10000); 
    }

    public void paint(Graphics g) {
        // Si no existe el buffer, crearlo
        if (bufferImage == null) {
            bufferImage = createImage(getWidth(), getHeight());
            bufferGraphics = bufferImage.getGraphics();
        }
        
        
        paintToBuffer(bufferGraphics);
        
        
        g.drawImage(bufferImage, 0, 0, this);
    }
    
    public void update(Graphics g) {
        // Evitar el borrado automático que causa parpadeo
        paint(g);
    }
    
    private void paintToBuffer(Graphics g) {
        
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());
        
        
        g.setColor(Color.GRAY);
        for (int i = 0; i <= 7; i++) {
            g.drawLine(10 + i * 60, 10, 10 + i * 60, 10 + 10 * 60);
        }
        for (int i = 0; i <= 10; i++) {
            g.drawLine(10, 10 + i * 60, 10 + 7 * 60, 10 + i * 60);
        }

        // Dibujar piezas
        grupo.dibujar(g);
        
        
        g.setColor(Color.BLACK);
        g.drawString("Max valor: " + grupo.getMaxValor(), 10, 620);
        g.drawString("Piezas activas: " + contarPiezasActivas(), 150, 620);
    }
    
    private int contarPiezasActivas() {
        int count = 0;
        for (Pieza p : grupo.getPiezas()) {
            if (p.estaActiva()) count++;
        }
        return count;
    }

    public void mousePressed(MouseEvent e) {
        seleccionada = null;
        for (Pieza p : grupo.getPiezas()) {
            if (p.estaActiva() &&
                e.getX() >= p.getX() && e.getX() <= p.getX() + 60 &&
                e.getY() >= p.getY() && e.getY() <= p.getY() + 60) {
                seleccionada = p;
                offsetX = e.getX() - p.getX();
                offsetY = e.getY() - p.getY();
                break;
            }
        }
    }

    public void mouseReleased(MouseEvent e) {
        if (seleccionada != null) {
            boolean fusionado = false;
            
            
            for (Pieza p : grupo.getPiezas()) {
                if (p != seleccionada && p.estaActiva() &&
                    Math.abs(seleccionada.getX() - p.getX()) < 40 &&
                    Math.abs(seleccionada.getY() - p.getY()) < 40 &&
                    p.getValor() == seleccionada.getValor()) {
                    
                    
                    p.aumentar();
                    seleccionada.desactivar();
                    fusionado = true;
                    break;
                }
            }

            if (!fusionado) {
                
                int nuevaX = ((seleccionada.getX() - 10 + 30) / 60) * 60 + 10;
                int nuevaY = ((seleccionada.getY() - 10 + 30) / 60) * 60 + 10;
                
                
                boolean posicionValida = nuevaX >= 10 && nuevaX < 10 + 7 * 60 &&
                                       nuevaY >= 10 && nuevaY < 10 + 10 * 60;
                
                
                boolean posicionLibre = !grupo.posicionOcupada(nuevaX, nuevaY);
                
                if (posicionValida && posicionLibre) {
                    
                    seleccionada.setX(nuevaX);
                    seleccionada.setY(nuevaY);
                    seleccionada.actualizarOrigen();
                } else {
                    
                    seleccionada.volverAOrigen();
                }
            }

            seleccionada = null;
            repaint();
        }
    }

    public void mouseDragged(MouseEvent e) {
        if (seleccionada != null) {
            seleccionada.setX(e.getX() - offsetX);
            seleccionada.setY(e.getY() - offsetY);
            repaint();
        }
    }

    public void mouseMoved(MouseEvent e) {}
    public void mouseClicked(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
    
    
    public void destroy() {
        if (timer != null) {
            timer.cancel();
        }
        
        if (bufferGraphics != null) {
            bufferGraphics.dispose();
        }
    }
}