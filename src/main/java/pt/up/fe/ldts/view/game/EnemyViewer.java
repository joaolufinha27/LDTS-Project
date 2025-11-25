package pt.up.fe.ldts.view.game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.elements.Enemy;

public class EnemyViewer implements ElementViewer<Enemy> {
    @Override
    public void draw(Enemy enemy, GUI gui) {
        gui.drawCharacter(enemy.getPosition().getX(), enemy.getPosition().getY(), 'E', "#00FF00");
    }
}