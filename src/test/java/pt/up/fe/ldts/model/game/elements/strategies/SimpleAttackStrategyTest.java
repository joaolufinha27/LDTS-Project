package pt.up.fe.ldts.model.game.elements.strategies;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Tower;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.*;

class SimpleAttackStrategyTest {

    @Test
    void testAttackInRange() {
        // 1. preparar
        Arena arena = mock(Arena.class);
        Tower tower = mock(Tower.class);
        Enemy enemy = mock(Enemy.class);

        // torre em (5, 5)
        when(tower.getPosition()).thenReturn(new Position(5, 5));

        // inimigo a distancia 3 (5, 8) -> manhattan |5-5| + |5-8| = 3
        // este e o limite maximo do alcance
        when(enemy.getPosition()).thenReturn(new Position(5, 8));
        when(enemy.getHp()).thenReturn(100);

        when(arena.getEnemies()).thenReturn(Collections.singletonList(enemy));

        // 2. executar
        new SimpleAttackStrategy().execute(tower, arena);

        // 3. verificar
        // deve atacar porque distancia 3 <= 3
        verify(enemy, times(1)).decreaseHealth(10);
    }

    @Test
    void testOutOfRange() {
        Arena arena = mock(Arena.class);
        Tower tower = mock(Tower.class);
        Enemy enemy = mock(Enemy.class);

        when(tower.getPosition()).thenReturn(new Position(5, 5));

        // inimigo a distancia 4 (5, 9) -> manhattan 4
        // fora do alcance
        when(enemy.getPosition()).thenReturn(new Position(5, 9));
        when(enemy.getHp()).thenReturn(100);

        when(arena.getEnemies()).thenReturn(Collections.singletonList(enemy));

        new SimpleAttackStrategy().execute(tower, arena);

        // nao deve atacar
        verify(enemy, never()).decreaseHealth(anyInt());
    }

    @Test
    void testIgnoreDeadEnemies() {
        Arena arena = mock(Arena.class);
        Tower tower = mock(Tower.class);

        // inimigo 1: morto (hp 0) mas perto
        Enemy deadEnemy = mock(Enemy.class);
        when(deadEnemy.getHp()).thenReturn(0);
        when(deadEnemy.getPosition()).thenReturn(new Position(5, 6)); // perto

        // inimigo 2: vivo e perto
        Enemy aliveEnemy = mock(Enemy.class);
        when(aliveEnemy.getHp()).thenReturn(10);
        when(aliveEnemy.getPosition()).thenReturn(new Position(5, 6)); // perto

        when(tower.getPosition()).thenReturn(new Position(5, 5));
        when(arena.getEnemies()).thenReturn(Arrays.asList(deadEnemy, aliveEnemy));

        new SimpleAttackStrategy().execute(tower, arena);

        // nao deve bater no morto
        verify(deadEnemy, never()).decreaseHealth(anyInt());
        // deve bater no vivo
        verify(aliveEnemy, times(1)).decreaseHealth(10);
    }
}