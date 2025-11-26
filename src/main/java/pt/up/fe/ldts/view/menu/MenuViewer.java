package pt.up.fe.ldts.view.menu;

import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.menu.Menu;
import pt.up.fe.ldts.view.Viewer;

public class MenuViewer extends Viewer<Menu> {
    public MenuViewer(Menu menu) {
        super(menu);
    }

    @Override
    public void draw(Menu menu, GUI gui) {
        gui.drawText(new Position(5, 5), "TOWER DEFENSE", "#FFFFFF");

        for (int i = 0; i < menu.getNumberEntries(); i++) {
            boolean selected = menu.isSelected(i);
            String color = selected ? "#FFD700" : "#FFFFFF"; // Dourado se selecionado
            gui.drawText(new Position(5, 7 + i), menu.getEntry(i), color);
        }
    }
}