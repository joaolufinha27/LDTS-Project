package pt.up.fe.ldts.view;

import pt.up.fe.ldts.gui.GUI;
import java.io.IOException;

public abstract class Viewer<T> {
    private final T model;

    public Viewer(T model) {
        this.model = model;
    }

    public T getModel() { return model; }

    public abstract void draw(T model, GUI gui);

    public void draw(GUI gui) throws IOException {
        gui.clear();
        draw(model, gui);
        gui.refresh();
    }
}