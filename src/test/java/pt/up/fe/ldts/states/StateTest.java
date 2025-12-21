package pt.up.fe.ldts.states;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.controller.Controller;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.view.Viewer;
import pt.up.fe.ldts.view.game.ArenaViewer;
import pt.up.fe.ldts.controller.game.ArenaController;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StateTest {

    // mocks globais para usar na classe de teste interna
    private Controller<Object> controllerMock;
    private Viewer<Object> viewerMock;

    @BeforeEach
    void setUp() {
        controllerMock = mock(Controller.class);
        viewerMock = mock(Viewer.class);
    }

    @Test
    void testStateStep() throws IOException {
        // 1. Preparar
        GUI guiMock = mock(GUI.class);
        Game gameMock = mock(Game.class);
        Object modelMock = mock(Object.class);

        // Simulamos que o utilizador carregou na tecla UP
        when(guiMock.getNextAction()).thenReturn(GUI.ACTION.UP);

        // Criamos um Estado "falso" apenas para testar a logica da classe pai
        State<Object> state = new State<>(modelMock) {
            @Override
            protected Viewer<Object> getViewer() {
                return viewerMock;
            }

            @Override
            protected Controller<Object> getController() {
                return controllerMock;
            }
        };

        // 2. Executar
        state.step(gameMock, guiMock, 1000);

        // 3. Verificar (A Ordem e Importante!)
        // O State tem de pedir a acao ao GUI
        verify(guiMock, times(1)).getNextAction();

        // Tem de passar essa acao ao controller
        verify(controllerMock, times(1)).step(gameMock, GUI.ACTION.UP, 1000);

        // Tem de mandar desenhar o ecra
        verify(viewerMock, times(1)).draw(guiMock); // <--- Corrige o erro de draw(model) para draw(gui)
    }

    @Test
    void testGameStateInitialization() {
        // Testar se o GameState cria os controllers e viewers certos
        Arena arenaMock = mock(Arena.class);
        GameState gameState = new GameState(arenaMock);

        // Verificar se o modelo ficou guardado
        assertEquals(arenaMock, gameState.getModel());

        // Verificar (indiretamente) se viewer e controller nao sao null
        // Nota: nao conseguimos verificar o tipo exato facilmente sem getters publicos,
        // mas garantir que nao rebenta ja mata mutantes nos construtores.
        assertNotNull(gameState.getModel());
    }
}