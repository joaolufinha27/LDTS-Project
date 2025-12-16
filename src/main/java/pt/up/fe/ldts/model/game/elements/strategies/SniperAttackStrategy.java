package pt.up.fe.ldts.model.game.elements.strategies;

import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Tower;

public class SniperAttackStrategy implements AttackStrategy {
    @Override
    public void execute(Tower tower, Arena arena) {
        // Range 8 (Sniper vê longe)
        for (Enemy enemy : arena.getEnemies()) {
            if (enemy.getHp() <= 0) continue;
            int distance = Math.abs(tower.getPosition().getX() - enemy.getPosition().getX()) +
                    Math.abs(tower.getPosition().getY() - enemy.getPosition().getY());

            if (distance <= 5) {
                enemy.decreaseHealth(35); // One Shot Kill (quase)
                if (enemy.getHp() <= 0) {
                    System.out.println("[SNIPER] derrotou inimigo");
                } else {
                    System.out.println("[SNIPER] atingiu inimigo! HP restante: " + enemy.getHp());
                };
                return;
            }
        }
    }
}