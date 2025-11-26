package pt.up.fe.ldts;

import pt.up.fe.ldts.gui.LanternaGUI;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.states.GameState;
import pt.up.fe.ldts.states.MenuState;
import pt.up.fe.ldts.states.State;
import pt.up.fe.ldts.model.game.arena.ArenaLoader;
import pt.up.fe.ldts.model.menu.Menu;

import java.awt.FontFormatException;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private final LanternaGUI gui;
    private State state;

    public Game() throws FontFormatException, IOException, URISyntaxException {
        // Cria a GUI
        this.gui = new LanternaGUI(20, 20);

        //Cria o Estado Inicial (O Jogo com uma Arena de 20x20)
        Arena arena = new ArenaLoader().createArenaFromFile("level1.txt");
        this.state = new MenuState(new Menu());
    }

    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        new Game().start();
    }

    private void start() throws IOException {
        int FPS = 30;
        int frameTime = 1000 / FPS;

        while (this.state != null) {
            long startTime = System.currentTimeMillis();


            // O Game manda o Estado avançar.
            // O Estado manda o Controller ler teclas e o Viewer desenhar.
            state.step(this, gui, startTime);

            long sleepTime = frameTime - (System.currentTimeMillis() - startTime);
            if (sleepTime > 0) {
                try {
                    Thread.sleep(sleepTime);
                } catch (InterruptedException e) {
                    // Ignorar
                }
            }
        }
        gui.close();
    }

    public void setState(State state) {
        this.state = state;
    }
}