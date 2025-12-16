package pt.up.fe.ldts.gui;

import pt.up.fe.ldts.model.Position;
import java.io.IOException;

public interface GUI {
    // 1. Definição das ações possíveis (O QUE FALTAVA)
    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT,BUILD_1,BUILD_2,BUILD_3}

    // 2. Método para ler o teclado
    ACTION getNextAction() throws IOException;

    // 3. Métodos de desenho
    void drawCharacter(int x, int y, char c, String color);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
    void drawText(Position position, String text, String color);
}