package pt.up.fe.ldts.states;

import pt.up.fe.ldts.controller.Controller;
import pt.up.fe.ldts.controller.menu.MenuController;
import pt.up.fe.ldts.model.menu.Menu;
import pt.up.fe.ldts.view.Viewer;
import pt.up.fe.ldts.view.menu.MenuViewer;

public class MenuState extends State<Menu> {
    public MenuState(Menu model) {
        super(model);
    }

    @Override
    protected Viewer<Menu> getViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    protected Controller<Menu> getController() {
        return new MenuController(getModel());
    }
}