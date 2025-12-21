package pt.up.fe.ldts.controller.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.menu.Menu;

import java.io.IOException;

import static org.mockito.Mockito.*;

class MenuControllerTest {

    private MenuController controller;
    private Menu menuMock;
    private Game gameMock;

    @BeforeEach
    void setUp() {
        // preparar os mocks
        menuMock = mock(Menu.class);
        gameMock = mock(Game.class);
        controller = new MenuController(menuMock);
    }

    @Test
    void stepUp() throws IOException {
        // quando carregamos para cima
        controller.step(gameMock, GUI.ACTION.UP, 100);

        // deve subir no menu
        verify(menuMock, times(1)).previousEntry();
    }

    @Test
    void stepDown() throws IOException {
        // quando carregamos para baixo
        controller.step(gameMock, GUI.ACTION.DOWN, 100);

        // deve descer no menu
        verify(menuMock, times(1)).nextEntry();
    }

    @Test
    void stepSelectExit() throws IOException {
        // fingir que estamos na opcao exit (indice 1)
        when(menuMock.isSelected(1)).thenReturn(true);

        // carregar enter
        controller.step(gameMock, GUI.ACTION.SELECT, 100);

        // o jogo deve fechar (state null)
        verify(gameMock, times(1)).setState(null);
    }
}