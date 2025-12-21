package pt.up.fe.ldts.model.game.arena;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Enemy;

import static org.junit.jupiter.api.Assertions.*;

class ArenaTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena(20, 20);
        arena.setBasePosition(new Position(10, 10)); // Base em (10,10)
    }

    @Test
    void testBaseDamage() {
        // Vida inicial 100
        assertEquals(100, arena.getBaseHealth());

        // Receber 10 de dano
        arena.takeDamage(10);
        assertEquals(90, arena.getBaseHealth());

        // Receber dano fatal
        arena.takeDamage(200);
        assertEquals(0, arena.getBaseHealth()); // Nao deve ser negativo
    }

    @Test
    void testEnemyReachingBase() {
        // Colocar inimigo mesmo em cima da base
        Enemy suicideBomber = new Enemy(10, 10, 10, 10, 25, 'A');


        arena.addEnemy(suicideBomber);

        // Mover inimigos (como ele esta na base, deve explodir)
        arena.moveEnemies();

        // 1. Inimigo deve desaparecer
        assertTrue(arena.getEnemies().isEmpty());
        // 2. Base deve perder vida (100 - 25 = 75)
        assertEquals(75, arena.getBaseHealth());
    }

    @Test
    void testSpawnLogic() {
        arena.setSpawnPosition(new Position(0, 0));

        // A arena ja comeca com waves carregadas no construtor
        // Vamos tentar fazer spawn

        // Verifica se nasce um inimigo
        arena.spawnNextEnemy();
        assertFalse(arena.getEnemies().isEmpty());

        Enemy e = arena.getEnemies().get(0);
        assertEquals(new Position(0, 0), e.getPosition());
    }

    @Test
    void testWaveProgression() {
        arena.setSpawnPosition(new Position(0, 0));

        // Simular fim de wave
        // 1. Esvaziar fila de spawn (chamar spawn ate nao dar mais)
        for(int i=0; i<10; i++) arena.spawnNextEnemy();

        // 2. Matar todos os inimigos
        arena.getEnemies().clear();

        // Agora a wave deve ter acabado
        assertTrue(arena.isWaveOver());
    }
}