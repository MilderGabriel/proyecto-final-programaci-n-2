package Vista;

import javax.swing.*;
import java.awt.*;

public class MenuSerpiente extends JPanel {
    private JLabel lblTitulo;
    private JButton start;
    private JButton exit;

    public MenuSerpiente() {
        setPreferredSize(new Dimension(500, 500));
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);
        inicializarLabel();
        inicializar_botones();
        addBotones();
    }

    private void inicializar_botones() {
        start = new JButton("START");
        start.setFont(new Font("Arial", Font.BOLD, 20));
        start.setPreferredSize(new Dimension(200, 50));
        start.setBackground(new Color(76, 175, 80));
        start.setForeground(Color.WHITE);
        start.setFocusPainted(false);


        exit = new JButton("EXIT");
        exit.setFont(new Font("Arial", Font.BOLD, 20));
        exit.setPreferredSize(new Dimension(200, 50));
        exit.setBackground(new Color(255,0,0));
        exit.setForeground(Color.WHITE);
        exit.setFocusPainted(false);

    }

    private void inicializarLabel(){
        lblTitulo= new JLabel("SNAKE GAME");
        lblTitulo.setFont(new Font("Impact", Font.BOLD, 60));
        lblTitulo.setForeground(Color.YELLOW);
    }

    private void addBotones() {
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);


        gbc.gridy = 0;
        add(lblTitulo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(start, gbc);

        gbc.gridy = 2;
        add(exit, gbc);
    }

    public JButton getStart() {
        return start;
    }
    public JButton getExit() {
        return exit;
    }
}
