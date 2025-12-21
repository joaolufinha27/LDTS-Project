package pt.up.fe.ldts.model.game.elements;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnemyTest {

    @Test
    void testEnemyTakesDamage() {
        // criar inimigo com 100 de vida
        Enemy enemy = new Enemy(0, 0, 100, 10, 10, 'A');

        // tirar 20 de vida
        enemy.decreaseHealth(20);

        // verificar se ficou com 80 (e nao 120 ou 100)
        assertEquals(80, enemy.getHp());
    }

    @Test
    void testEnemyIsDead() {
        Enemy enemy = new Enemy(0, 0, 10, 10, 10, 'A');

        // tirar a vida toda
        enemy.decreaseHealth(10);

        // verificar se o hp e zero ou menos
        assertEquals(0, enemy.getHp());
    }
}