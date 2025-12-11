package Modelo;

import java.awt.*;

public enum TipoDecoracion {
    FLOR(Color.PINK, "FLOR"),
    PIEDRA(Color.GRAY, "PIEDRA"),
    ARBUSTO(new Color(34, 139, 34), "ARBUSTO"),
    HONGO(new Color(255, 140, 0), "HONGO");

    private Color color;
    private String nombre;

    TipoDecoracion(Color color, String nombre) {
        this.color = color;
        this.nombre = nombre;
    }
    public Color getColor() {
        return color;
    }
}