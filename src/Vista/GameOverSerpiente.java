package Vista;

import javax.swing.*;
import java.awt.*;

public class GameOverSerpiente extends JPanel {
    private JLabel lblGameOver;
    private JLabel lblPuntaje;
    private JButton btnReiniciar;
    private JButton btnSalir;

    public GameOverSerpiente() {
        setPreferredSize(new Dimension(500, 500));
        setLayout(new GridBagLayout());
        setBackground(new Color(34, 34, 34));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);


        lblGameOver = new JLabel("GAME OVER");
        lblGameOver.setFont(new Font("Impact", Font.BOLD, 60));
        lblGameOver.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(lblGameOver, gbc);


        lblPuntaje = new JLabel("Puntaje: 0");
        lblPuntaje.setFont(new Font("Arial", Font.BOLD, 30));
        lblPuntaje.setForeground(Color.WHITE);
        gbc.gridy = 1;
        add(lblPuntaje, gbc);

        btnReiniciar = new JButton("REINICIAR");
        btnReiniciar.setFont(new Font("Arial", Font.BOLD, 20));
        btnReiniciar.setPreferredSize(new Dimension(200, 50));
        btnReiniciar.setBackground(new Color(76, 175, 80));
        btnReiniciar.setForeground(Color.WHITE);
        btnReiniciar.setFocusPainted(false);
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        add(btnReiniciar, gbc);


        btnSalir = new JButton("SALIR");
        btnSalir.setFont(new Font("Arial", Font.BOLD, 20));
        btnSalir.setPreferredSize(new Dimension(200, 50));
        btnSalir.setBackground(new Color(244, 67, 54));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        gbc.gridy = 4;
        add(btnSalir, gbc);
    }

    public void setPuntajeFinal(int puntaje) {
        lblPuntaje.setText("Puntaje Final: " + puntaje);
    }

    public JButton getBtnReiniciar() {
        return btnReiniciar;
    }

    public JButton getBtnSalir() {
        return btnSalir;
    }
}