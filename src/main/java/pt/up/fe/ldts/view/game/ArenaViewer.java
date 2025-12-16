package pt.up.fe.ldts.view.game;

import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Element;
import pt.up.fe.ldts.view.Viewer;
import pt.up.fe.ldts.model.Position;

import java.util.List;

public class ArenaViewer extends Viewer<Arena> {
    public ArenaViewer(Arena arena) {
        super(arena);
    }

    @Override
    public void draw(Arena arena, GUI gui) {
        // desenhar Paredes
        drawElements(gui, arena.getWalls(), new WallViewer());
        //desenhar Inimigos
        drawElements(gui, arena.getEnemies(), new EnemyViewer());

        //desenhar Torres
        drawElements(gui, arena.getTowers(), new TowerViewer());

        //desenhar Herói
        new HeroViewer().draw(arena.getHero(), gui);

        if (arena.getSpawnPosition() != null) {
            // Desenha um 'S' em Cinzento Claro ou Branco
            gui.drawCharacter(arena.getSpawnPosition().getX(), arena.getSpawnPosition().getY(), 'S', "#CCCCCC");
        }

        // Desenhar a Base (V) - Onde tens de proteger
        if (arena.getBasePosition() != null) {
            // Desenha um 'V' em Verde Brilhante
            gui.drawCharacter(arena.getBasePosition().getX(), arena.getBasePosition().getY(), 'V', "#00FF00");
        }

        gui.drawText(new Position(0, 19), "Money: " + arena.getMoney(), "#FFD700");//Amarelo
        gui.drawText(new Position(12, 19), "HP: " + getModel().getBaseHealth(), "#FF0000"); // Vermelho
    }

    private <T extends Element> void drawElements(GUI gui, List<T> elements, ElementViewer<T> viewer) {
        for (T element : elements) {
            viewer.draw(element, gui);
        }
    }
}