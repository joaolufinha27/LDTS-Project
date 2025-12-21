package pt.up.fe.ldts.view.menu;

import org.junit.jupiter.api.Test;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.menu.Menu;

import static org.mockito.Mockito.*;

class MenuViewerTest {

    @Test
    void testDrawMenuElements() {
        // 1. preparar mocks
        Menu menu = mock(Menu.class);
        GUI gui = mock(GUI.class);
        MenuViewer viewer = new MenuViewer(menu);

        // configurar menu com 2 opcoes: start (selecionado) e exit (nao)
        when(menu.getNumberEntries()).thenReturn(2);
        when(menu.getEntry(0)).thenReturn("Start");
        when(menu.isSelected(0)).thenReturn(true); // selecionado

        when(menu.getEntry(1)).thenReturn("Exit");
        when(menu.isSelected(1)).thenReturn(false); // nao selecionado

        // 2. executar
        viewer.draw(menu, gui);

        // 3. verificar
        // titulo fixo
        verify(gui, times(1)).drawText(new Position(5, 5), "TOWER DEFENSE", "#FFFFFF");

        // primeira opcao (selecionada -> dourado #FFD700)
        verify(gui, times(1)).drawText(new Position(5, 7), "Start", "#FFD700");

        // segunda opcao (nao selecionada -> branco #FFFFFF)
        verify(gui, times(1)).drawText(new Position(5, 8), "Exit", "#FFFFFF");
    }
}
