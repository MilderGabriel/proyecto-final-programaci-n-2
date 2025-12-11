package Vista;

import Modelo.Comida;
import Modelo.TipoDecoracion;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class JPanelSerpiente extends JPanel {
    private static final int TAMAÑO_CELDA = 20;
    private int[] serpienteX = {300, 280, 260, 240, 220};
    private int[] serpienteY = {400, 400, 400, 400, 400};
    private int longitud = 5;

    private List<Comida> comidas;

    private int[] decoracionX;
    private int[] decoracionY;
    private TipoDecoracion[] tipoDecoracion;
    private int cantidadDecoraciones = 0;

    private int puntaje = 0;
    private int tiempoManzanaDorada = 10;

    public JPanelSerpiente() {
        setBackground(new Color(6, 64, 43));
        setPreferredSize(new Dimension(600, 780));
        setFocusable(true);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        dibujarDecoraciones(g);
        dibujarSerpiente(g);
        dibujarComidas(g);
        dibujarPuntos(g);
        dibujarContador(g);
    }

    private void dibujarSerpiente(Graphics g) {
        for (int i = 0; i < longitud; i++) {
            if (i % 2 == 0) {
                g.setColor(Color.BLACK);
            }
            else {
                g.setColor(Color.BLUE);
            }
            g.fillRect(serpienteX[i], serpienteY[i], TAMAÑO_CELDA, TAMAÑO_CELDA);
        }
    }


    private void dibujarComidas(Graphics g) {
            if (comidas == null) {
                return;
            }
            for (Comida comida : comidas) {
                if(!comida.isActiva()) continue;
                g.setColor(comida.getColor());
                g.fillOval(comida.getPosicionX(),comida.getPosicionY(),TAMAÑO_CELDA, TAMAÑO_CELDA);
                g.setColor(Color.BLACK);
                g.drawOval(comida.getPosicionX(), comida.getPosicionY(), TAMAÑO_CELDA, TAMAÑO_CELDA);
            }
    }

    private void dibujarDecoraciones(Graphics g) {
        for (int i = 0; i < cantidadDecoraciones; i++) {
            if (tipoDecoracion[i] == null) {
                continue;
            }

            g.setColor(tipoDecoracion[i].getColor());

            switch (tipoDecoracion[i]) {
                case FLOR:
                    g.fillOval(decoracionX[i] + 5, decoracionY[i] + 5, 10, 10);
                    g.fillOval(decoracionX[i], decoracionY[i] + 5, 8, 8);
                    g.fillOval(decoracionX[i] + 12, decoracionY[i] + 5, 8, 8);
                    g.fillOval(decoracionX[i] + 5, decoracionY[i], 8, 8);
                    g.fillOval(decoracionX[i] + 5, decoracionY[i] + 12, 8, 8);
                    break;
                case PIEDRA:
                    int[] xPuntos = {decoracionX[i], decoracionX[i] + 15, decoracionX[i] + 18, decoracionX[i] + 10, decoracionX[i] + 2};
                    int[] yPuntos = {decoracionY[i] + 15, decoracionY[i] + 18, decoracionY[i] + 10, decoracionY[i], decoracionY[i] + 5};
                    g.fillPolygon(xPuntos, yPuntos, 5);
                    break;
                case ARBUSTO:
                    g.fillOval(decoracionX[i], decoracionY[i], 8, 8);
                    g.fillOval(decoracionX[i] + 6, decoracionY[i] + 4, 10, 10);
                    g.fillOval(decoracionX[i] + 10, decoracionY[i], 8, 8);
                    break;
                case HONGO:
                    g.fillOval(decoracionX[i], decoracionY[i], 18, 12);
                    g.setColor(new Color(245, 222, 179));
                    g.fillRect(decoracionX[i] + 6, decoracionY[i] + 10, 6, 8);
                    break;
            }
        }
    }


    private void dibujarPuntos(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Impact", Font.BOLD, 24));
        g.drawString("Puntaje: " + puntaje, 20, 20);
    }

    private void dibujarContador(Graphics g) {
        g.setColor(new Color(255, 215, 0));
        g.setFont(new Font("Impact", Font.BOLD, 24));
        g.drawString("Contador: " + tiempoManzanaDorada + "s", 450, 20);

    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
        repaint();
    }

    public void setTiempoManzanaDorada(int tiempoManzanaDorada) {
        this.tiempoManzanaDorada = tiempoManzanaDorada;
        repaint();
    }

    public void setComidas(List<Comida> comidas) {
        this.comidas = comidas;
        repaint();
    }

    public void setDecoracion(int[] decoracionX, int[] decoracionY, TipoDecoracion[] tipoDecoracion, int cantidad) {
        if (this.decoracionX == null || this.decoracionX.length < cantidad) {
            this.decoracionX = new int[cantidad];
            this.decoracionY = new int[cantidad];
            this.tipoDecoracion = new TipoDecoracion[cantidad];
        }
        this.cantidadDecoraciones = cantidad;
        for (int i = 0; i < cantidad; i++) {
            this.decoracionX[i] = decoracionX[i];
            this.decoracionY[i] = decoracionY[i];
            this.tipoDecoracion[i] = tipoDecoracion[i];
        }
        repaint();
    }

    public void setSerpiente(int[] serpienteX, int[] serpienteY, int longitud) {
        this.serpienteX = serpienteX;
        this.serpienteY = serpienteY;
        this.longitud = longitud;
        repaint();
    }
}