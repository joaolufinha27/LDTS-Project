package pt.up.fe.ldts.view.game;

import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.elements.Enemy;

public class EnemyViewer implements ElementViewer<Enemy> {
    @Override
    public void draw(Enemy enemy, GUI gui) {
        //define a cor baseada no tipo de inimigo (símbolo)
        String color = "#FF0000"; // Vermelho (Padrão)

        if (enemy.getSymbol() == 'A') color = "#00FF00";      // Goblin = Verde
        else if (enemy.getSymbol() == 'B') color = "#0000FF"; // Ogre = Azul
        else if (enemy.getSymbol() == 'C') color = "#FF00FF"; // Boss = Roxo

       //desenha o inimigo
        gui.drawCharacter(
                enemy.getPosition().getX(),
                enemy.getPosition().getY(),
                enemy.getSymbol(),
                color
        );
    }
}