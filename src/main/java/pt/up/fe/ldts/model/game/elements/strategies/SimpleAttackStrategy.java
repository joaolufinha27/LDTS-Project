package pt.up.fe.ldts.model.game.elements.strategies;

import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Tower;

public class SimpleAttackStrategy implements AttackStrategy{
    @Override
    public void execute(Tower tower, Arena arena) {
        for (Enemy enemy : arena.getEnemies()) {
            if (enemy.getHp() <= 0) continue;
            // Distância de Manhattan (|x1-x2| + |y1-y2|)
            int distance = Math.abs(tower.getPosition().getX() - enemy.getPosition().getX()) +
                    Math.abs(tower.getPosition().getY() - enemy.getPosition().getY());

            if (distance <= 3) { // Range 3
                enemy.decreaseHealth(10);// Dano normal
                if(enemy.getHp()<=0){
                    System.out.println("Simple derrotou inimigo!");
                }
                else {
                System.out.println("Simple atacou inimigo! HP restante: " + enemy.getHp());
                }
                return; // Ataca apenas 1 por turno
            }
        }
    }
}
