package pt.up.fe.ldts.model.game.arena;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.model.Position;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ArenaLoaderTest {

    @Test
    void testLoadArena() throws IOException {
        ArenaLoader loader = new ArenaLoader();

        // carregar o ficheiro que criaste em test/resources
        Arena arena = loader.createArenaFromFile("testArena.txt");

        // verificar dimensoes (2 largura, 3 altura)
        assertEquals(2, arena.getWidth());
        assertEquals(3, arena.getHeight());

        // verificar elementos
        // (0,0) deve ser Heroi
        assertEquals(new Position(0, 0), arena.getHero().getPosition());

        // (1,0) deve ser Parede '#'
        assertFalse(arena.getWalls().isEmpty());
        assertEquals(new Position(1, 0), arena.getWalls().get(0).getPosition());

        // (0,1) Spawn 'S'
        assertEquals(new Position(0, 1), arena.getSpawnPosition());

        // (1,1) Base 'V'
        assertEquals(new Position(1, 1), arena.getBasePosition());

        // (0,2) Inimigo 'A'
        assertFalse(arena.getEnemies().isEmpty());
        assertEquals('A', arena.getEnemies().get(0).getSymbol());
    }

    @Test
    void testFileNotFound() {
        ArenaLoader loader = new ArenaLoader();
        // tentar abrir ficheiro que nao existe
        assertThrows(IOException.class, () -> loader.createArenaFromFile("naoexiste.txt"));
    }
}
