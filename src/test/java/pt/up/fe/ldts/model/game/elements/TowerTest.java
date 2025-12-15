package pt.up.fe.ldts.model.game.elements;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;

import java.util.List;

import static org.mockito.Mockito.*;

public class TowerTest {

    @Test
    public void testTowerAttacksEnemy() {
        // 1. Preparation
        Tower tower = new Tower(10, 10);

        // Precisamos de um Mock da Arena, porque a torre pede os inimigos à Arena
        Arena arenaMock = mock(Arena.class);
        Enemy enemyMock = mock(Enemy.class);

        // Temos de simular que o inimigo está PERTO da torre (para a estratégia simples funcionar)
        when(enemyMock.getPosition()).thenReturn(new Position(10, 11));

        // Ensinamos a Arena a devolver uma lista que contém o nosso inimigo mock
        when(arenaMock.getEnemies()).thenReturn(List.of(enemyMock));

        // 2. Action
        tower.executeStrategy(arenaMock);

        // 3. Verification
        verify(enemyMock, times(1)).decreaseHealth(34);
    }
}