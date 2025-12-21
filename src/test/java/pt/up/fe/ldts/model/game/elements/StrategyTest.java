package pt.up.fe.ldts.model.game.elements.strategies;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Tower;

import java.util.Collections;

import static org.mockito.Mockito.*;

class StrategyTest {

    // --- TESTES RAPID FIRE ---

    @Test
    void testRapidFireDamageAndRange() {
        // 1. preparar
        Arena arena = mock(Arena.class);
        Tower tower = mock(Tower.class);
        Enemy enemy = mock(Enemy.class);

        when(tower.getPosition()).thenReturn(new Position(5, 5));

        // inimigo a distancia 4 (limite maximo)
        // |5-5| + |5-9| = 4
        when(enemy.getPosition()).thenReturn(new Position(5, 9));
        when(enemy.getHp()).thenReturn(20);

        when(arena.getEnemies()).thenReturn(Collections.singletonList(enemy));

        // 2. executar
        RapidFireStrategy strategy = new RapidFireStrategy();
        strategy.execute(tower, arena);

        // 3. verificar
        // dano deve ser 5
        verify(enemy, times(1)).decreaseHealth(5);
    }

    @Test
    void testRapidFireCooldown() throws InterruptedException {
        // preparar
        Arena arena = mock(Arena.class);
        Tower tower = mock(Tower.class);
        Enemy enemy = mock(Enemy.class);

        when(tower.getPosition()).thenReturn(new Position(0, 0));
        when(enemy.getPosition()).thenReturn(new Position(0, 1)); // bem perto
        when(enemy.getHp()).thenReturn(100);
        when(arena.getEnemies()).thenReturn(Collections.singletonList(enemy));

        RapidFireStrategy strategy = new RapidFireStrategy();

        // 1. primeiro tiro (deve acertar)
        strategy.execute(tower, arena);
        verify(enemy, times(1)).decreaseHealth(5);

        // 2. segundo tiro imediato (deve falhar pelo cooldown)
        strategy.execute(tower, arena);
        // ainda so foi chamado 1 vez (o verify conta o total)
        verify(enemy, times(1)).decreaseHealth(5);

        // 3. esperar passar o cooldown (150ms)
        Thread.sleep(200);

        // 4. terceiro tiro (deve acertar)
        strategy.execute(tower, arena);
        // agora o total deve ser 2
        verify(enemy, times(2)).decreaseHealth(5);
    }

    // --- TESTES SNIPER ---

    @Test
    void testSniperStrategyAttack() {
        // 1. preparar
        Arena arena = mock(Arena.class);
        Tower tower = mock(Tower.class);
        Enemy enemy = mock(Enemy.class);

        when(tower.getPosition()).thenReturn(new Position(0, 0));

        // inimigo a distancia 5 (limite maximo do codigo atual)
        when(enemy.getPosition()).thenReturn(new Position(0, 5));
        when(enemy.getHp()).thenReturn(50);

        when(arena.getEnemies()).thenReturn(Collections.singletonList(enemy));

        // 2. executar
        SniperAttackStrategy strategy = new SniperAttackStrategy();
        strategy.execute(tower, arena);

        // 3. verificar
        // dano massivo de 35
        verify(enemy, times(1)).decreaseHealth(35);
    }

    @Test
    void testSniperRangeLimit() {
        Arena arena = mock(Arena.class);
        Tower tower = mock(Tower.class);
        Enemy enemy = mock(Enemy.class);

        when(tower.getPosition()).thenReturn(new Position(0, 0));

        // inimigo a distancia 6 (fora do alcance 5)
        when(enemy.getPosition()).thenReturn(new Position(0, 6));
        when(enemy.getHp()).thenReturn(50);

        when(arena.getEnemies()).thenReturn(Collections.singletonList(enemy));

        new SniperAttackStrategy().execute(tower, arena);

        // nao deve atacar
        verify(enemy, never()).decreaseHealth(anyInt());
    }
}