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
        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 7; col++) {
                int valor = r.nextInt(4) + 1;
                piezas.add(new Pieza(valor, 10 + col * 70, 10 + fila * 70));
            }
        }
    }

    public void subirFila() {
        for (Pieza p : piezas) {
            p.setY(p.getY() - 70);
        }
    }

    public void cargarFila() {
        int max = getMaxValor();
        for (int col = 0; col < 7; col++) {
            int valor = r.nextInt(max) + 1;
            piezas.add(new Pieza(valor, 10 + col * 70, 10 + 5 * 70));
        }
    }

    public int getMaxValor() {
        int max = 1;
        for (Pieza p : piezas) {
            if (p.getValor() > max) max = p.getValor();
        }
        return max;
    }

    public ArrayList<Pieza> getPiezas() {
        return piezas;
    }

    public void dibujar(Graphics g) {
        for (Pieza p : piezas) {
            if (p.estaActiva()) {
                g.setColor(getColor(p.getValor()));
                g.fillRect(p.getX(), p.getY(), 60, 60);
                g.setColor(Color.BLACK);
                g.drawRect(p.getX(), p.getY(), 60, 60);
                g.drawString(String.valueOf(p.getValor()), p.getX() + 25, p.getY() + 35);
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