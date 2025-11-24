package pt.up.fe.ldts.gui;

import pt.up.fe.ldts.model.Position;
import java.io.IOException;

public interface GUI {
    void drawCharacter(int x, int y, char c, String color);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
}