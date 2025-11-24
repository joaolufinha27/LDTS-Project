package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Enemy;

public class Arena {
    private final int largura;
    private final int comprimento;
    private Position heroPosition; // O nosso cursor

    public Arena(int largura, int comprimento) {
        this.largura = largura;
        this.comprimento = comprimento;
        this.heroPosition = new Position(10, 10); // Começa no meio
    }

    public int getLargura() { return largura; }
    public int getComprimento() { return comprimento; }

    public Position getHeroPosition() {
        return heroPosition;
    }

    public void setHeroPosition(Position position) {
        this.heroPosition = position;
    }
}
