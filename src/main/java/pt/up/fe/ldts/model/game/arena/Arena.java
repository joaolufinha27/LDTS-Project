package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.Position;

public class Arena {
    private final int largura;
    private final int comprimento;
    private Position heroPosition; // O nosso cursor

    public Arena(int largura, int comprimento) {
        this.largura = largura;
        this.comprimento = comprimento;
        this.heroPosition = new Position(10, 10); // Começa no meio
    }

    public int getWidth() { return largura; }
    public int getHeight() { return comprimento; }

    public Position getHeroPosition() {
        return heroPosition;
    }

    public void setHeroPosition(Position position) {
        this.heroPosition = position;
    }
}
