package pt.up.fe.ldts.controller;

import pt.up.fe.ldts.Game;
import pt.up.fe.ldts.gui.GUI;
import java.io.IOException;

public abstract class Controller<T> {
    private final T model;

    public Controller(T model) {
        this.model = model;
    }

    public T getModel() { return model; }

    // Adicionei o parametro 'Game game' para poderes mudar de Estado no futuro
    public abstract void step(Game game, GUI.ACTION action, long time) throws IOException;
}