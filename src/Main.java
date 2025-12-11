import Controlador.ControladorJuego;
import Controlador.GameListener;
import Modelo.Juego;
import Vista.GameOverSerpiente;
import Vista.JFrameSerpiente;
import Vista.JPanelSerpiente;
import Vista.MenuSerpiente;

void main() {
    JFrameSerpiente ventana = new JFrameSerpiente();

    JPanelSerpiente panel_serpiente = ventana.getPanel_serpiente();
    MenuSerpiente menu_serpiente = ventana.getMenu_serpiente();
    GameOverSerpiente gameOver_serpiente = ventana.getGameOver_serpiente();

    Juego juego = new Juego();

    ControladorJuego controlador = new ControladorJuego(juego, panel_serpiente);
    controlador.setGameListener(new GameListener() {
        @Override
        public void onGameOver(int puntajeFinal) {
            ventana.MostrarGameOver(puntajeFinal);
        }
    });

    panel_serpiente.addKeyListener(controlador);

    menu_serpiente.getStart().addActionListener(e -> {
        ventana.MostrarMenu();
        ventana.MostrarJuego();
        controlador.actualizarVista();
        panel_serpiente.requestFocusInWindow();
        controlador.iniciar();
    });

    menu_serpiente.getExit().addActionListener(e -> {
        System.exit(0);
    });

    gameOver_serpiente.getBtnReiniciar().addActionListener(e -> {
        controlador.detener();
        controlador.reiniciarJuego();
        ventana.MostrarJuego();
        panel_serpiente.addKeyListener(controlador);
        controlador.actualizarVista();
        panel_serpiente.requestFocusInWindow();
        controlador.iniciar();
    });


    gameOver_serpiente.getBtnSalir().addActionListener(e -> {
        System.exit(0);
    });
}