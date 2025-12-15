package pt.up.fe.ldts.model.game.elements;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.strategies.SimpleAttackStrategy;
import pt.up.fe.ldts.model.game.elements.strategies.SniperAttackStrategy;

import java.util.List;

import static org.mockito.Mockito.*;

class StrategyTest {

    @Test
    void testSimpleStrategyAttack() {
        // 1. Preparação
        Arena arena = mock(Arena.class);
        Tower tower = new Tower(10, 10); // Torre no (10, 10)

        // Inimigo perto (Distância 2)
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(10, 12));

        when(arena.getEnemies()).thenReturn(List.of(enemy));

        // 2. Ação
        tower.executeStrategy(arena);

        // 3. Verificação
        verify(enemy, times(1)).decreaseHealth(34);
    }

    @Test
    void testSniperStrategyAttack() {
        // 1. Preparação
        Arena arena = mock(Arena.class);
        Tower tower = new Tower(10, 10);
        // Mudamos a estratégia para Sniper
        tower.setStrategy(new SniperAttackStrategy());

        // Inimigo longe (Distância 7) - O Simple não chegaria aqui
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(10, 17));

        when(arena.getEnemies()).thenReturn(List.of(enemy));

        // 2. Ação
        tower.executeStrategy(arena);

        // 3. Verificação
        verify(enemy, times(1)).decreaseHealth(100);
    }

    @Test
    void testSniperRangeLimit() {
        // 1. Preparação
        Arena arena = mock(Arena.class);
        Tower tower = new Tower(10, 10);
        tower.setStrategy(new SniperAttackStrategy());

        // Inimigo MUITO longe (Distância 9) - O Sniper só vê até 8
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(10, 19));

        when(arena.getEnemies()).thenReturn(List.of(enemy));

        // 2. Ação
        tower.executeStrategy(arena);

        // 3. Verificação
        // Ninguém deve ser atacado
        verify(enemy, never()).decreaseHealth(anyInt());
    }
}