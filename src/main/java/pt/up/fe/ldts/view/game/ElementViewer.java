package pt.up.fe.ldts.view.game;

import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.elements.Element;

public interface ElementViewer<T extends Element> {
    void draw(T element, GUI gui);
}