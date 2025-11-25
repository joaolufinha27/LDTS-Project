package pt.up.fe.ldts.states;

import pt.up.fe.ldts.controller.Controller;
import pt.up.fe.ldts.controller.game.ArenaController;
import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.view.Viewer;
import pt.up.fe.ldts.view.game.ArenaViewer;

public class GameState extends State<Arena> {
    public GameState(Arena arena) {
        super(arena);
    }

    @Override
    protected Viewer<Arena> getViewer() {
        return new ArenaViewer(getModel());
    }

    @Override
    protected Controller<Arena> getController() {
        return new ArenaController(getModel());
    }
}