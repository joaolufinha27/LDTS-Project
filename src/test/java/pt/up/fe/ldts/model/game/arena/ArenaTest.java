package pt.up.fe.ldts.model.game.arena;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pt.up.fe.ldts.model.game.elements.Enemy;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

public class ArenaTest {

    @Test
    public void testRemoveDeadEnemies() {
        //preparation
        //criamos uma arena 40x20
        Arena arena = new Arena(40, 20);

        //criamos 2 inimigos usando mocks: um vivo e um morto
        Enemy aliveEnemy = Mockito.mock(Enemy.class);
        Enemy deadEnemy = Mockito.mock(Enemy.class);

        //ensinamos os mocks a responderem sobre a sua vida
        when(aliveEnemy.getHp()).thenReturn(10);  // vivo
        when(deadEnemy.getHp()).thenReturn(0);    // morto

        //adicionar os inimigos à arena (precisamos de um méthod para isto na Arena,
        //feito após este teste falhar)
        //assumindo agora que a Arena tem setEnemies ou addEnemy:
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(aliveEnemy);
        enemies.add(deadEnemy);
        arena.setEnemies(enemies);

        //action
        //vamos chamar um méthod novo que verificará quem morreu
        //adicionado posteriormente em Arena
        arena.verifyMonsterDeaths();

        //verification
        //a lista deve ter agora apenas 1 elemento (o vivo)
        assertEquals(1, arena.getEnemies().size());
        assertEquals(aliveEnemy, arena.getEnemies().get(0));
    }


    //teste para
    @Test
    public void testMoveEnemies() {
        // preparation
        //criamos uma arena com dimensões 40 por 20
        Arena arena = new Arena(40, 20);
        //criamos um Mock
        Enemy enemyMock = Mockito.mock(Enemy.class);

        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemyMock);
        arena.setEnemies(enemies);

        //action
        // vamos obrigar a Arena a ter um méthod para mover tudo
        arena.moveEnemies();

        //verification
        //verificamos se a Arena chamou o metodo move(arena) corretamente
        verify(enemyMock, times(1)).move(arena);
    }
}