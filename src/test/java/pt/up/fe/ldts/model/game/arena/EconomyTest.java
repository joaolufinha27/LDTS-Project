package pt.up.fe.ldts.model.game.arena;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Tower;

import static org.junit.jupiter.api.Assertions.*;

class EconomyTest {

    @Test
    void testBuyTowerSuccess() {
        Arena arena = new Arena(10, 10);
        arena.setMoney(100);

        Tower tower = new Tower(5, 5);
        tower.setCost(50);

        // deve conseguir comprar
        boolean result = arena.addTower(tower);

        assertTrue(result);
        assertEquals(50, arena.getMoney()); // 100 - 50 = 50
        assertTrue(arena.getTowers().contains(tower));
    }

    @Test
    void testBuyTowerFailNoMoney() {
        Arena arena = new Arena(10, 10);
        arena.setMoney(40); // so tem 40

        Tower tower = new Tower(5, 5);
        tower.setCost(50); // custa 50

        // nao deve conseguir comprar
        boolean result = arena.addTower(tower);

        assertFalse(result);
        assertEquals(40, arena.getMoney()); // saldo inalterado
        assertFalse(arena.getTowers().contains(tower));
    }

    @Test
    void testEarnMoneyOnKill() {
        Arena arena = new Arena(10, 10);
        arena.setMoney(0);

        // criar inimigo com reward 20
        Enemy enemy = new Enemy(1, 1, 10, 20, 5, 'A');


        arena.addEnemy(enemy);

        // matar o inimigo (hp = 0)
        enemy.decreaseHealth(10);
        arena.verifyMonsterDeaths();

        // verificar se ganhou dinheiro
        assertEquals(20, arena.getMoney());
        assertTrue(arena.getEnemies().isEmpty());
    }
}