package pt.up.fe.ldts.model.game.elements.strategies;

import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Tower;

public class RapidFireStrategy implements AttackStrategy {

    private long lastAttackTime = 0;

    @Override
    public void execute(Tower tower, Arena arena) {
        // 1. Verifica o Cooldown
        long now = System.currentTimeMillis();
        if (now - lastAttackTime < 150) {
            return;
        }

        // 2. Procura inimigos
        for (Enemy enemy : arena.getEnemies()) {
            if (enemy.getHp() <= 0) continue;
            // Distância de Manhattan
            int distance = Math.abs(tower.getPosition().getX() - enemy.getPosition().getX()) +
                    Math.abs(tower.getPosition().getY() - enemy.getPosition().getY());

            // Alcance Médio (4) - um pouco mais que a básica, menos que o Sniper
            if (distance <= 4) {
                enemy.decreaseHealth(5);// Dano Baixo
                if(enemy.getHp()<=0){
                    System.out.println("RapidFire derrotou Inimigo!");
                }
                else{
                System.out.println("RapidFire atingiu inimigo. HP: " + enemy.getHp());}

                lastAttackTime = now; // Atualiza o tempo do último tiro
                return; // Só ataca 1 inimigo por vez
            }
        }
    }
}