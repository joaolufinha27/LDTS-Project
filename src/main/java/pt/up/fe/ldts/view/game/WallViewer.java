package pt.up.fe.ldts.view.game;

import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.elements.Wall;

public class WallViewer implements ElementViewer<Wall> {
    @Override
    public void draw(Wall wall, GUI gui) {
        // Desenha a parede como '#' com cor cinzenta
        gui.drawCharacter(wall.getPosition().getX(), wall.getPosition().getY(), '#', "#333333");
    }
}