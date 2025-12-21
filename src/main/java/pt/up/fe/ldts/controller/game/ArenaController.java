package pt.up.fe.ldts.controller.game;

import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.controller.Controller;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Wall;
import pt.up.fe.ldts.model.game.elements.strategies.AttackStrategy;
import pt.up.fe.ldts.model.game.elements.strategies.RapidFireStrategy;
import pt.up.fe.ldts.model.game.elements.strategies.SimpleAttackStrategy;
import pt.up.fe.ldts.model.game.elements.strategies.SniperAttackStrategy;

import java.io.IOException;

public class ArenaController extends Controller<Arena> {

    private static final long TIME_BETWEEN_MOVES = 500;
    private static final long TIME_BETWEEN_SPAWNS = 2000;

    private long lastMovement;
    private long lastSpawnTime;

    public ArenaController(Arena arena) {
        super(arena);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {

        if (action == GUI.ACTION.UP) moveHero(getModel().getHero().getPosition().getUp());
        if (action == GUI.ACTION.DOWN) moveHero(getModel().getHero().getPosition().getDown());
        if (action == GUI.ACTION.RIGHT) moveHero(getModel().getHero().getPosition().getRight());
        if (action == GUI.ACTION.LEFT) moveHero(getModel().getHero().getPosition().getLeft());

        // construcao
        if (action == GUI.ACTION.BUILD_1) {
            tryToBuildTower(new SimpleAttackStrategy(), 50 ,'T');
        }

        // tecla 2: rapid fire ($100)
        if (action == GUI.ACTION.BUILD_2) {
            tryToBuildTower(new RapidFireStrategy(), 100 , 'R');
        }

        // tecla 3: sniper ($150)
        if (action == GUI.ACTION.BUILD_3) {
            tryToBuildTower(new SniperAttackStrategy(), 150 , 'S');
        }

        // sair do jogo
        if (action == GUI.ACTION.QUIT) {
            game.setState(null);
        }

        // logica temporal (movimento dos inimigos)
        if (time - lastMovement > TIME_BETWEEN_MOVES) {
            getModel().moveEnemies();
            towerAttack();

            if (getModel().isWaveOver()) {
                getModel().startNextWave();
            }
            lastMovement = time;
        }

        // logica temporal (spawn)
        if (time - lastSpawnTime > TIME_BETWEEN_SPAWNS) {
            getModel().spawnNextEnemy();
            lastSpawnTime = time;
        }

        // verificação de game over (fora do tempo para ser verificado sempre)
        if (getModel().getBaseHealth() <= 0) {
            System.out.println("GAME OVER! A Base foi destruída.");
            game.setState(null); // ou mudar para new GameOverState(model)
        }
    }


    private void tryToBuildTower(AttackStrategy strategy, int cost, char symbol) {
        Position target = getModel().getHero().getPosition();
        Wall wallToDestroy = null;

        // verifica se estamos em cima de uma parede
        for (Wall wall : getModel().getWalls()) {
            if (wall.getPosition().equals(target)) {
                wallToDestroy = wall;
                break;
            }
        }

        if (wallToDestroy != null) {
            Tower newTower = new Tower(target.getX(), target.getY());
            newTower.setStrategy(strategy);
            newTower.setCost(cost);
            newTower.setSymbol(symbol);

            // tenta adicionar a torre (verifica se tem dinheiro)
            if (getModel().addTower(newTower)) {
                getModel().getWalls().remove(wallToDestroy);
                String nomeTorre = switch (symbol){
                    case 'S' -> "SNIPER";
                    case 'R' -> "RAPID_FIRE";
                    default -> "SIMPLE"; //'T'
                };
                System.out.println("CONSTRUCAO: Torre " + nomeTorre + " criada! (Custo: " + cost + ")");
            } else {
                System.out.println("Não tens dinheiro suficiente! Custa: " + cost);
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
            tower.executeStrategy(getModel());
        }
        // remove os mortos e da dinheiro
        getModel().verifyMonsterDeaths();
    }
}