/*
 Clase destinada al conjunto de piezas
 */
package Examen3ev_DavidMaicasValero;

import java.awt.*;
import java.util.*;

public class GrupoPiezas {
    private ArrayList<Pieza> piezas;
    private Random r;

    public GrupoPiezas() {
        piezas = new ArrayList<>();
        r = new Random();
    }

    public void inicializar() {
        piezas.clear();
        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 7; col++) {
                int valor = r.nextInt(4) + 1; // Valores aleatorios entre 1 y 4
                piezas.add(new Pieza(valor, 10 + col * 60, 10 + fila * 60));
            }
        }
    }

    public void subirFila() {
        // Eliminar piezas que salen del tablero (fila superior)
        Iterator<Pieza> iterator = piezas.iterator();
        while (iterator.hasNext()) {
            Pieza p = iterator.next();
            if (p.estaActiva()) {
                if (p.getY() <= 10) {
                    // Si está en la primera fila, se elimina
                    iterator.remove();
                } else {
                    // Subir la pieza una fila
                    p.setY(p.getY() - 60);
                    p.actualizarOrigen();
                }
            }
        }
    }

    public void cargarFila() {
        int max = getMaxValor();
        for (int col = 0; col < 7; col++) {
            int valor = r.nextInt(max) + 1;
            
            piezas.add(new Pieza(valor, 10 + col * 60, 10 + 9 * 60));
        }
    }

    public int getMaxValor() {
        int max = 1;
        for (Pieza p : piezas) {
            if (p.estaActiva() && p.getValor() > max) {
                max = p.getValor();
            }
        }
        return max;
    }

    public ArrayList<Pieza> getPiezas() {
        return piezas;
    }

    //Para verificar si una posición está ocupada
    public boolean posicionOcupada(int x, int y) {
        for (Pieza p : piezas) {
            if (p.estaActiva() && p.getX() == x && p.getY() == y) {
                return true;
            }
        }
        return false;
    }

    public void dibujar(Graphics g) {
        for (Pieza p : piezas) {
            if (p.estaActiva()) {
                g.setColor(getColor(p.getValor()));
                g.fillRect(p.getX(), p.getY(), 60, 60);
                g.setColor(Color.BLACK);
                g.drawRect(p.getX(), p.getY(), 60, 60);
                
                // Centrar mejor el texto
                FontMetrics fm = g.getFontMetrics();
                String texto = String.valueOf(p.getValor());
                int textoX = p.getX() + (60 - fm.stringWidth(texto)) / 2;
                int textoY = p.getY() + (60 + fm.getAscent()) / 2;
                g.drawString(texto, textoX, textoY);
            }
        }
    }

    private Color getColor(int v) {
        switch (v) {
            case 1: return Color.LIGHT_GRAY;
            case 2: return Color.CYAN;
            case 3: return Color.GREEN;
            case 4: return Color.YELLOW;
            case 5: return Color.ORANGE;
            case 6: return Color.PINK;
            case 7: return Color.MAGENTA;
            case 8: return Color.RED;
            case 9: return Color.BLUE;
            case 10: return Color.DARK_GRAY;
            default: return Color.WHITE;
        }
    }
}