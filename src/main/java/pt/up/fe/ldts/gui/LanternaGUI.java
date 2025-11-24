package pt.up.fe.ldts.gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class LanternaGUI implements GUI {
    private final Screen screen;

    public LanternaGUI(int width, int height) throws IOException {
        Terminal terminal = new DefaultTerminalFactory().setInitialTerminalSize(new TerminalSize(width, height)).createTerminal();
        this.screen = new TerminalScreen(terminal);
        this.screen.setCursorPosition(null);
        this.screen.startScreen();
        this.screen.doResizeIfNecessary();
    }

    @Override
    public void drawCharacter(int x, int y, char c, String color) {
        screen.setCharacter(x, y, new com.googlecode.lanterna.TextCharacter(c, TextColor.Factory.fromString(color), TextColor.ANSI.DEFAULT));
    }

    @Override
    public void clear() { screen.clear(); }

    @Override
    public void refresh() throws IOException { screen.refresh(); }

    @Override
    public void close() throws IOException { screen.close(); }
}