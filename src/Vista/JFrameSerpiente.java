package Vista;

import javax.swing.*;
import java.awt.*;

public class JFrameSerpiente extends JFrame {
    private final JPanelSerpiente panel_serpiente;
    private final MenuSerpiente menu;
    private final GameOverSerpiente gameOver;
    private static final String Titulo = "Juego de la Serpiente Programación 2";
    private boolean juegoIniciado = false;

    public JFrameSerpiente() {
        setTitle(Titulo);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        menu = new MenuSerpiente();
        add(menu, BorderLayout.CENTER);

        panel_serpiente = new JPanelSerpiente();
        panel_serpiente.setVisible(false);

        gameOver = new GameOverSerpiente();
        gameOver.setVisible(false);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

    }

    public void MostrarJuego() {
        menu.setVisible(false);
        gameOver.setVisible(false);

        getContentPane().removeAll();

        add(panel_serpiente, BorderLayout.CENTER);
        panel_serpiente.setVisible(true);
        panel_serpiente.requestFocusInWindow();

        juegoIniciado = true;

        revalidate();
        repaint();
        pack();
        setLocationRelativeTo(null);
    }

    public void MostrarGameOver(int puntajeFinal) {
        panel_serpiente.setVisible(false);

        getContentPane().removeAll();

        add(gameOver, BorderLayout.CENTER);
        gameOver.setVisible(true);
        gameOver.setPuntajeFinal(puntajeFinal);

        juegoIniciado = false;

        revalidate();
        repaint();
        pack();
        setLocationRelativeTo(null);
    }

    public void MostrarMenu() {
        panel_serpiente.setVisible(false);
        gameOver.setVisible(false);

        getContentPane().removeAll();

        add(menu, BorderLayout.CENTER);
        menu.setVisible(true);

        juegoIniciado = true;

        revalidate();
        repaint();
        pack();
        setLocationRelativeTo(null);
    }

    public JPanelSerpiente getPanel_serpiente() {
        return panel_serpiente;
    }
    public MenuSerpiente getMenu_serpiente() {
        return menu;
    }
    public GameOverSerpiente getGameOver_serpiente() {
        return gameOver;
    }

}
