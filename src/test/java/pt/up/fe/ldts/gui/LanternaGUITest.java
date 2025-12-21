package pt.up.fe.ldts.gui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pt.up.fe.ldts.model.Position;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class LanternaGUITest {

    private Screen screen;
    private LanternaGUI gui;
    private TextGraphics textGraphics;

    @BeforeEach
    void setUp() {
        screen = mock(Screen.class);
        textGraphics = mock(TextGraphics.class);

        // quando pedirem graphics, devolver o nosso mock
        when(screen.newTextGraphics()).thenReturn(textGraphics);

        // usar o construtor de teste
        gui = new LanternaGUI(screen);
    }

    @Test
    void drawCharacter() {
        // desenhar
        gui.drawCharacter(1, 1, 'X', "#333333");

        // verificar se chamou o lanterna corretamente
        verify(textGraphics, times(1)).setForegroundColor(TextColor.Factory.fromString("#333333"));
        verify(textGraphics, times(1)).putString(1, 1, "X");
    }

    @Test
    void drawText() {
        gui.drawText(new Position(1, 1), "Hello", "#333333");

        verify(textGraphics, times(1)).setForegroundColor(TextColor.Factory.fromString("#333333"));
        verify(textGraphics, times(1)).putString(1, 1, "Hello");
    }

    @Test
    void testActions() throws IOException {
        // testar seta cima
        when(screen.pollInput()).thenReturn(new KeyStroke(KeyType.ArrowUp));
        assertEquals(GUI.ACTION.UP, gui.getNextAction());

        // testar seta direita
        when(screen.pollInput()).thenReturn(new KeyStroke(KeyType.ArrowRight));
        assertEquals(GUI.ACTION.RIGHT, gui.getNextAction());

        // testar quit (letra q)
        when(screen.pollInput()).thenReturn(new KeyStroke('q', false, false));
        assertEquals(GUI.ACTION.QUIT, gui.getNextAction());

        // testar quit (fechar janela)
        when(screen.pollInput()).thenReturn(new KeyStroke(KeyType.EOF));
        assertEquals(GUI.ACTION.QUIT, gui.getNextAction());

        // testar tecla 1 (build)
        when(screen.pollInput()).thenReturn(new KeyStroke('1', false, false));
        assertEquals(GUI.ACTION.BUILD_1, gui.getNextAction());
    }
}
