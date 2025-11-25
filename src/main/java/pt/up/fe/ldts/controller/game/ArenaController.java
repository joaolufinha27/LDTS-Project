package pt.up.fe.ldts.controller.game;

import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.controller.Controller;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Tower;

import java.io.IOException;

public class ArenaController extends Controller<Arena> {

    public ArenaController(Arena arena) {
        super( arena);
    }

    public void step(Game game, GUI.ACTION action, long time) throws IOException {

        if (action == GUI.ACTION.UP) moveHero(getModel().getHero().getPosition().getUp());
        if (action == GUI.ACTION.DOWN) moveHero(getModel().getHero().getPosition().getDown());
        if (action == GUI.ACTION.RIGHT) moveHero(getModel().getHero().getPosition().getRight());
        if (action == GUI.ACTION.LEFT) moveHero(getModel().getHero().getPosition().getLeft());

        if(action == GUI.ACTION.SELECT){
            Position target = getModel().getHero().getPosition();
            if(!getModel().isOccupied(target)){
                getModel().addTower(new Tower(target.getX(), target.getY()));
                System.out.println("Torre construída!");
            }
        }

        //adicionado para o game loop
        //a cada passo do jogo, os inimigos devem mover-se
        getModel().moveEnemies();
    }

    private void moveHero(Position position) {
        if (getModel().isEmpty(position)) {
            getModel().getHero().setPosition(position);
        }
    }

}