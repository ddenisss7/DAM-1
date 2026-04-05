import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Juego extends Applet implements MouseListener, MouseMotionListener {
    GrupoPiezas grupo;
    Pieza seleccionada;
    int offsetX, offsetY;

    public void init() {
        setSize(520, 520);
        grupo = new GrupoPiezas();
        grupo.inicializar();
        addMouseListener(this);
        addMouseMotionListener(this);

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                grupo.subirFila();
                grupo.cargarFila();
                repaint();
            }
        }, 10000, 10000);
    }

    public void paint(Graphics g) {
        // Dibujar grid
        g.setColor(Color.GRAY);
        for (int i = 0; i <= 7; i++) {
            g.drawLine(10 + i * 70, 10, 10 + i * 70, 430);
        }
        for (int i = 0; i <= 6; i++) {
            g.drawLine(10, 10 + i * 70, 500, 10 + i * 70);
        }

        grupo.dibujar(g);
    }

    public void mousePressed(MouseEvent e) {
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
                    Math.abs(seleccionada.getX() - p.getX()) < 30 &&
                    Math.abs(seleccionada.getY() - p.getY()) < 30 &&
                    p.getValor() == seleccionada.getValor()) {
                    p.aumentar();
                    seleccionada.desactivar();
                    fusionado = true;
                    break;
                }
            }

            // Ajustar al grid
            int nuevaX = ((seleccionada.getX() - 10 + 35) / 70) * 70 + 10;
            int nuevaY = ((seleccionada.getY() - 10 + 35) / 70) * 70 + 10;
            if (!fusionado &&
                nuevaX >= 10 && nuevaX < 10 + 7 * 70 &&
                nuevaY >= 10 && nuevaY < 10 + 6 * 70) {
                seleccionada.setX(nuevaX);
                seleccionada.setY(nuevaY);
            } else if (!fusionado) {
                seleccionada.volverAOrigen();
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
}