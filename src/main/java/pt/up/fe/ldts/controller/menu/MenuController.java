package pt.up.fe.ldts.controller.menu;

import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.controller.Controller;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.arena.ArenaLoader;
import pt.up.fe.ldts.model.menu.Menu;
import pt.up.fe.ldts.states.GameState;

import java.io.IOException;

public class MenuController extends Controller<Menu> {
    public MenuController(Menu menu) {
        super(menu);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                if (getModel().isSelected(0)) { // Start
                    game.setState(new GameState(new ArenaLoader().createArenaFromFile("level1.txt")));
                }
                if (getModel().isSelected(1)) { // Exit
                    game.setState(null);
                }
        }
    }
}