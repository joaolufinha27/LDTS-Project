package pt.up.fe.ldts.controller.game;

import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.controller.Controller;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Tower;

import java.io.IOException;

public class ArenaController extends Controller<Arena> {

    private long lastMovement;//variável para controlar o tempo dos inimigos

    public ArenaController(Arena arena) {
        super( arena);
        this.lastMovement = 0;
    }

    public void step(Game game, GUI.ACTION action, long time) throws IOException {

        if (action == GUI.ACTION.UP) moveHero(getModel().getHero().getPosition().getUp());
        if (action == GUI.ACTION.DOWN) moveHero(getModel().getHero().getPosition().getDown());
        if (action == GUI.ACTION.RIGHT) moveHero(getModel().getHero().getPosition().getRight());
        if (action == GUI.ACTION.LEFT) moveHero(getModel().getHero().getPosition().getLeft());

        if(action == GUI.ACTION.SELECT){
            Position target = getModel().getHero().getPosition();
            pt.up.fe.ldts.model.game.elements.Wall wallToDestroy = null;
            for (pt.up.fe.ldts.model.game.elements.Wall wall : getModel().getWalls()) {
                if (wall.getPosition().equals(target)) {
                    wallToDestroy = wall;
                    break;
                }
            }
            if (wallToDestroy != null) {
                Tower newTower = new Tower(target.getX(), target.getY());
                if (getModel().addTower(newTower)) {
                    //Só removemos a parede SE a torre for aceite(tem dinheiro)
                    getModel().getWalls().remove(wallToDestroy);
                    System.out.println("Parede transformada em Torre!");
                } else {
                    System.out.println("Não tens dinheiro suficiente!");
                    // A parede fica quieta onde está
                }
            } else {
                System.out.println("Só podes construir em cima de terreno (#)!");
            }
        }

        //Sair do Jogo
        if (action == GUI.ACTION.QUIT) {
            game.setState(null);
        }

        // Movimento dos Inimigos (Com Temporizador!)
        // Só se movem se tiverem passado 500ms desde a última vez
        if (time - lastMovement > 500) {
            getModel().moveEnemies();
            lastMovement = time;
        }
    }

    private void moveHero(Position position) {
        if (getModel().isInBounds(position)) {
            getModel().getHero().setPosition(position);
        }
    }

}