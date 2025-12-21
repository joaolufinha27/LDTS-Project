package pt.up.fe.ldts.view.game;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Enemy;

import static org.mockito.Mockito.*;

class EnemyViewerTest {

    @Test
    void testDrawColors() {
        GUI gui = mock(GUI.class);
        EnemyViewer viewer = new EnemyViewer();

        // teste goblin (A) -> verde
        Enemy goblin = mock(Enemy.class);
        when(goblin.getPosition()).thenReturn(new Position(1, 1));
        when(goblin.getSymbol()).thenReturn('A');
        viewer.draw(goblin, gui);
        verify(gui).drawCharacter(1, 1, 'A', "#00FF00");

        // teste ogre (B) -> azul
        Enemy ogre = mock(Enemy.class);
        when(ogre.getPosition()).thenReturn(new Position(2, 2));
        when(ogre.getSymbol()).thenReturn('B');
        viewer.draw(ogre, gui);
        verify(gui).drawCharacter(2, 2, 'B', "#0000FF");

        // teste boss (C) -> roxo
        Enemy boss = mock(Enemy.class);
        when(boss.getPosition()).thenReturn(new Position(3, 3));
        when(boss.getSymbol()).thenReturn('C');
        viewer.draw(boss, gui);
        verify(gui).drawCharacter(3, 3, 'C', "#FF00FF");

        // teste padrao -> vermelho
        Enemy basic = mock(Enemy.class);
        when(basic.getPosition()).thenReturn(new Position(4, 4));
        when(basic.getSymbol()).thenReturn('X');
        viewer.draw(basic, gui);
        verify(gui).drawCharacter(4, 4, 'X', "#FF0000");
    }
}
