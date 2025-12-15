package pt.up.fe.ldts.controller.game;

import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.controller.Controller;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Wall;

import java.io.IOException;

public class ArenaController extends Controller<Arena> {

    private static final long TIME_BETWEEN_MOVES = 500;
    private static final int TOWER_DAMAGE = 5;
    private static final int TOWER_RANGE = 3;

    private long lastMovement;//variável para controlar o tempo dos inimigos

    public ArenaController(Arena arena) {
        super( arena);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {

        if (action == GUI.ACTION.UP) moveHero(getModel().getHero().getPosition().getUp());
        if (action == GUI.ACTION.DOWN) moveHero(getModel().getHero().getPosition().getDown());
        if (action == GUI.ACTION.RIGHT) moveHero(getModel().getHero().getPosition().getRight());
        if (action == GUI.ACTION.LEFT) moveHero(getModel().getHero().getPosition().getLeft());

        //Construção
        if (action == GUI.ACTION.SELECT) {
            tryToBuildTower();
        }

        //Sair do Jogo
        if (action == GUI.ACTION.QUIT) {
            game.setState(null);
        }

        //Lógica temporal
        if (time - lastMovement > TIME_BETWEEN_MOVES) {
            getModel().moveEnemies();
            towerAttack();
            lastMovement = time;
        }
    }


        private void tryToBuildTower() {
            Position target = getModel().getHero().getPosition();
            Wall wallToDestroy = null;

            // Verifica se estamos em cima de uma parede
            for (Wall wall : getModel().getWalls()) {
                if (wall.getPosition().equals(target)) {
                    wallToDestroy = wall;
                    break;
                }
            }

            if (wallToDestroy != null) {
                Tower newTower = new Tower(target.getX(), target.getY());

                // Tenta adicionar a torre (verifica se tem dinheiro)
                if (getModel().addTower(newTower)) {
                    getModel().getWalls().remove(wallToDestroy);
                    System.out.println("Parede transformada em Torre!");
                } else {
                    System.out.println("Não tens dinheiro suficiente!");
                }
            } else {
                System.out.println("Só podes construir em cima de terreno (#)!");
            }
        }

    private void moveHero(Position position) {
        if (getModel().isInBounds(position)) {
            getModel().getHero().setPosition(position);
        }
    }

    private void towerAttack() {
        for (Tower tower : getModel().getTowers()) {
            for (Enemy enemy : getModel().getEnemies()) {
                // Calcula a distância
                int distance = Math.abs(tower.getPosition().getX() - enemy.getPosition().getX()) +
                        Math.abs(tower.getPosition().getY() - enemy.getPosition().getY());

                // Se o inimigo estiver a 3 casas ou menos
                if (distance <= TOWER_RANGE) {
                    enemy.decreaseHealth(TOWER_DAMAGE);// Tira 5 de vida
                    break;
                }
            }
        }
        // Remove os mortos e dá dinheiro
        getModel().verifyMonsterDeaths();
    }

}