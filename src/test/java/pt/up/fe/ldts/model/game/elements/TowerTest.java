package pt.up.fe.ldts.model.game.elements;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

public class TowerTest {

    @Test
    public void testTowerAttacksEnemy() {
        //preparation
        Tower tower = new Tower(10, 10);
        //criamos um inimigo mock para controlarmos o que acontece com ele
        Enemy enemyMock = Mockito.mock(Enemy.class);

        // action
        tower.attack(enemyMock);
        
        //aqui queremos garantir que a torre tira, por exemplo, 10 de vida
        verify(enemyMock, times(1)).decreaseHealth(34);
    }
}