package pt.up.fe.ldts.view.game;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Wall;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.*;

class ArenaViewerTest {

    @Test
    void testDrawEverything() {
        // 1. preparar mocks
        GUI gui = mock(GUI.class);
        Arena arena = mock(Arena.class);

        // preparar elementos da arena
        when(arena.getWalls()).thenReturn(Arrays.asList(new Wall(1, 1)));
        when(arena.getEnemies()).thenReturn(Arrays.asList(new Enemy(2, 2, 10, 10, 10, 'A')));
        when(arena.getTowers()).thenReturn(Arrays.asList(new Tower(3, 3)));
        when(arena.getHero()).thenReturn(new Hero(5, 5));

        // preparar posicoes especiais
        when(arena.getSpawnPosition()).thenReturn(new Position(0, 0));
        when(arena.getBasePosition()).thenReturn(new Position(19, 19));

        // preparar info de texto
        when(arena.getMoney()).thenReturn(500);
        when(arena.getBaseHealth()).thenReturn(100);

        // 2. executar
        ArenaViewer viewer = new ArenaViewer(arena);
        viewer.draw(arena, gui);

        // 3. verificar
        verify(gui, times(1)).drawCharacter(1, 1, '#', "#333333"); // parede
        verify(gui, times(1)).drawCharacter(2, 2, 'A', "#00FF00"); // inimigo
        verify(gui, times(1)).drawCharacter(3, 3, 'T', "#0000FF"); // torre

        verify(gui, times(1)).drawCharacter(5, 5, 'X', "#FF0000");

        // verificar base e spawn
        verify(gui, times(1)).drawCharacter(0, 0, 'S', "#CCCCCC");
        verify(gui, times(1)).drawCharacter(19, 19, 'V', "#00FF00");

        // verificar texto
        verify(gui, times(1)).drawText(new Position(0, 19), "Money: 500", "#FFD700");
        verify(gui, times(1)).drawText(new Position(12, 19), "HP: 100", "#FF0000");
    }
}