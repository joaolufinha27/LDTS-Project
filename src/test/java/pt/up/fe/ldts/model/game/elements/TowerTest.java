package pt.up.fe.ldts.model.game.elements;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.strategies.AttackStrategy;

import java.util.Collections;

import static org.mockito.Mockito.*;

class TowerTest {

    @Test
    void testTowerAttacksEnemy() {
        // 1. preparar
        Arena arenaMock = mock(Arena.class);
        Enemy enemyMock = mock(Enemy.class);

        // Configurar o inimigo com vida > 0 para ser atacável
        when(enemyMock.getPosition()).thenReturn(new Position(5, 6));
        when(enemyMock.getHp()).thenReturn(10); // <--- IMPORTANTE
        when(arenaMock.getEnemies()).thenReturn(Collections.singletonList(enemyMock));

        Tower tower = new Tower(5, 5);
        AttackStrategy strategyMock = mock(AttackStrategy.class);
        tower.setStrategy(strategyMock);

        // 2. executar
        tower.executeStrategy(arenaMock);

        // 3. verificar
        // Agora verificamos o método 'execute' e não 'attack'
        verify(strategyMock, times(1)).execute(tower, arenaMock);
    }
}