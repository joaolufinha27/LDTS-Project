package pt.up.fe.ldts.model.game.arena;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.Position;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class EconomyTest {

    @Test
    //teste para ver se ganhamos dinheiro quando matamos um inimigo
    public void testGainMoneyOnKill() {
        Arena arena = new Arena(40, 20);
        //vamos assumir que o jogo começa com 100 moedas
        arena.setMoney(100);

        //criamos um inimigo usando mock
        Enemy enemy = Mockito.mock(Enemy.class);
        //ensinamos que este inimigo dá 10 moedas de recompensa
        when(enemy.getReward()).thenReturn(10);

        //simulamos a morte do inimigo (precisaremos deste méthod na Arena)
        arena.processEnemyKill(enemy);

        assertEquals(110, arena.getMoney());
    }

    @Test
    //teste para testar o que acontece quando compramos uma torre e temos dinheiro
    public void testBuyTowerSuccess() {
        //criamos uma arena 40 por 20
        Arena arena = new Arena(40, 20);
        arena.setMoney(100);

        //criamos uma torre usando mock
        Tower tower = Mockito.mock(Tower.class);
        when(tower.getCost()).thenReturn(50);
        when(tower.getPosition()).thenReturn(new Position(5,5));

        //tentamos adicionar a torre
        arena.addTower(tower);

        //deve ter gasto o dinheiro e adicionado a torre
        assertEquals(50, arena.getMoney());
        assertEquals(1, arena.getTowers().size());
    }

    @Test
    //teste para testar o que acontece quando compramos uma torre sem dinheiro
    public void testBuyTowerNoMoney() {
        Arena arena = new Arena(40, 20);
        arena.setMoney(20); //pouco dinheiro -> menos que o necessário para comprar a torre

        Tower tower = Mockito.mock(Tower.class);
        when(tower.getCost()).thenReturn(50); //custa mais do que temos
        when(tower.getPosition()).thenReturn(new Position(5,5));

        //tentamos adicionar a torre à arena -> impossível porque não temos dinheiro suficiente
        arena.addTower(tower);

        //o dinheiro não deve mudar e a torre não deve ser construída
        assertEquals(20, arena.getMoney());
        assertEquals(0, arena.getTowers().size());
    }
}
