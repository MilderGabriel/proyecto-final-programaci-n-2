package Modelo;

import java.util.Random;

public class Decoracion {
    private int[] posicionX;
    private int[] posicionY;
    private TipoDecoracion[] tipoDecoracion;
    private int cantidad;
    private Random random;


    public Decoracion(int cantidad) {
        this.cantidad = cantidad;
        posicionX = new int[cantidad];
        posicionY = new int[cantidad];
        tipoDecoracion = new TipoDecoracion[cantidad];
        random = new Random();
        generarTodasLasPosiciones();
    }

    public void generarTodasLasPosiciones() {
        for (int i = 0; i < cantidad; i++) {
            generarNuevaPosicion(i);
        }
    }

    private void generarNuevaPosicion(int index) {
        posicionX[index] = random.nextInt((27)+ 2) * 20;
        posicionY[index] = random.nextInt((36)+ 2) * 20;
        tipoDecoracion[index] = generarTipoDecoracion();
    }

    private TipoDecoracion generarTipoDecoracion() {
        int probabilidad = random.nextInt(100);

        if (probabilidad < 40) {
            return TipoDecoracion.FLOR;
        } else if (probabilidad < 65) {
            return TipoDecoracion.PIEDRA;
        } else if (probabilidad < 85) {
            return TipoDecoracion.ARBUSTO;
        } else {
            return TipoDecoracion.HONGO;
        }
    }

    public int[] getPosicionX() {
        return posicionX;
    }

    public int[] getPosicionY() {
        return posicionY;
    }

    public TipoDecoracion[] getTipoDecoracion() {
        return tipoDecoracion;
    }

    public int getCantidad() {
        return cantidad;
    }
}