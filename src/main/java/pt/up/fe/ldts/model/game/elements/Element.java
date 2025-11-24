package pt.up.fe.ldts.model.game.elements;

import pt.up.fe.ldts.model.Position;

// É abstracta porque não vamos criar "Elementos" genéricos, só Herois ou Paredes
public abstract class Element {
    private Position position;

    public Element(int x, int y) {
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return this.position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}