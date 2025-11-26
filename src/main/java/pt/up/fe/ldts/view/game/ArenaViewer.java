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
        gui.drawText(new Position(0, 19), "Money: " + arena.getMoney(), "#FFD700");
    }

    private <T extends Element> void drawElements(GUI gui, List<T> elements, ElementViewer<T> viewer) {
        for (T element : elements) {
            viewer.draw(element, gui);
        }
    }
}