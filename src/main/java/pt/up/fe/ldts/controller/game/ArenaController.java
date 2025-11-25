package pt.up.fe.ldts.controller.game;

import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Tower;

import java.io.IOException;

public class ArenaController {
    private final Arena arena;

    public ArenaController(Arena arena) {
        this.arena = arena;
    }

    public void step(GUI gui, GUI.ACTION action, long time) throws IOException {

        if (action == GUI.ACTION.UP) moveHero(arena.getHero().getPosition().getUp());
        if (action == GUI.ACTION.DOWN) moveHero(arena.getHero().getPosition().getDown());
        if (action == GUI.ACTION.RIGHT) moveHero(arena.getHero().getPosition().getRight());
        if (action == GUI.ACTION.LEFT) moveHero(arena.getHero().getPosition().getLeft());

        if(action == GUI.ACTION.SELECT){
            Position target = arena.getHero().getPosition();
            if(!arena.isOccupied(target)){
                arena.addTower(new Tower(target.getX(), target.getY()));
            }
        }
    }

    private void moveHero(Position position) {
        if (getModel().isEmpty(position)) {
            getModel().getHero().setPosition(position);
        }
    }

    private Arena getModel() {
        return arena;
    }
}