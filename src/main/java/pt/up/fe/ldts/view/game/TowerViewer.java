package pt.up.fe.ldts.view.game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.elements.Tower;

public class TowerViewer implements ElementViewer<Tower> {
    @Override
    public void draw(Tower tower, GUI gui) {
        gui.drawCharacter(tower.getPosition().getX(), tower.getPosition().getY(), tower.getSymbol(), "#0000FF");
    }
}