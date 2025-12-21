package pt.up.fe.ldts.controller.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Wall;

import java.io.IOException;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ArenaControllerTest {

    private ArenaController controller;
    private Arena arenaMock;
    private Game gameMock;
    private Hero heroMock; // Variável para o mock do Herói

    @BeforeEach
    void setUp() {
        // 1. Criar TODOS os mocks necessários
        arenaMock = mock(Arena.class);
        gameMock = mock(Game.class);
        heroMock = mock(Hero.class); // <--- ESTA LINHA É CRÍTICA! (Sem ela dá NullPointer)

        // 2. Ensinar a Arena a devolver o nosso heroMock quando pedirem o herói
        when(arenaMock.getHero()).thenReturn(heroMock);

        // 3. Configurar uma posição padrão para o herói (para não dar erro se alguém pedir)
        when(heroMock.getPosition()).thenReturn(new Position(5, 5));

        // 4. Inicializar o controlador
        controller = new ArenaController(arenaMock);
    }

    @Test
    void testTowerAttack() throws IOException {
        // preparar
        Tower towerMock = mock(Tower.class);
        when(arenaMock.getTowers()).thenReturn(Collections.singletonList(towerMock));

        // executar (tempo > 500ms para disparar lógica de ataque)
        controller.step(gameMock, GUI.ACTION.NONE, 1000);

        // verificar
        verify(towerMock, times(1)).executeStrategy(arenaMock);
    }

    @Test
    void testAddTowerOnSelect() throws IOException {
        // preparar
        Wall wallMock = new Wall(5, 5);
        when(arenaMock.getWalls()).thenReturn(new java.util.ArrayList<>(Collections.singletonList(wallMock)));
        when(arenaMock.getMoney()).thenReturn(999);
        when(arenaMock.addTower(any(Tower.class))).thenReturn(true);

        // executar
        controller.step(gameMock, GUI.ACTION.BUILD_1, 100);

        // verificar
        verify(arenaMock, times(1)).addTower(any(Tower.class));
    }

    @Test
    void testGameOverCondition() throws IOException {
        // preparar (vida a 0)
        when(arenaMock.getBaseHealth()).thenReturn(0);

        // executar
        controller.step(gameMock, GUI.ACTION.NONE, 100);

        // verificar (jogo fecha)
        verify(gameMock, times(1)).setState(null);
    }

    @Test
    void testBuildTowerSuccess() throws IOException {
        // 1. Preparar
        // Heroi já está em (5,5) pelo setUp, mas existe parede lá
        Wall wall = new Wall(5, 5);
        when(arenaMock.getWalls()).thenReturn(new java.util.ArrayList<>(java.util.Collections.singletonList(wall)));

        // Modelo aceita a torre
        when(arenaMock.addTower(any(Tower.class))).thenReturn(true);

        // 2. Executar
        controller.step(gameMock, GUI.ACTION.BUILD_1, 100);

        // 3. Verificar
        verify(arenaMock, times(1)).addTower(any());
        // Parede removida
        assertFalse(arenaMock.getWalls().contains(wall));
    }

    @Test
    void testCannotBuildOnEmptyFloor() throws IOException {
        // Lista de paredes vazia
        when(arenaMock.getWalls()).thenReturn(new java.util.ArrayList<>());

        // Tentar construir
        controller.step(gameMock, GUI.ACTION.BUILD_1, 100);

        // Nao deve fazer nada
        verify(arenaMock, never()).addTower(any());
    }

    @Test
    void testCannotBuildNoMoney() throws IOException {
        // Parede existe
        Wall wall = new Wall(5, 5);
        when(arenaMock.getWalls()).thenReturn(new java.util.ArrayList<>(java.util.Collections.singletonList(wall)));

        // Modelo REJEITA (falta de dinheiro)
        when(arenaMock.addTower(any())).thenReturn(false);

        // Tentar construir RapidFire (tecla 2)
        controller.step(gameMock, GUI.ACTION.BUILD_2, 100);

        // Tentou adicionar...
        verify(arenaMock, times(1)).addTower(any());
        // ...mas falhou, parede mantém-se
        assertTrue(arenaMock.getWalls().contains(wall));
    }
}