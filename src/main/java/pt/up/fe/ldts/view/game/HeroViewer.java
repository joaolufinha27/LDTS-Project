package pt.up.fe.ldts.view.game;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.elements.Hero;

public class HeroViewer implements ElementViewer<Hero> {
    @Override
    public void draw(Hero hero, GUI gui) {
        gui.drawCharacter(hero.getPosition().getX(), hero.getPosition().getY(), 'X', "#FF0000");
    }
}