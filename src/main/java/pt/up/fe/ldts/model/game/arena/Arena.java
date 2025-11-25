package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Enemy;

public class Arena {
    private final int largura;
    private final int comprimento;
    private Hero hero; // O nosso cursor

    public Arena(int largura, int comprimento) {
        this.largura = largura;
        this.comprimento = comprimento;
        this.hero = new Hero(10, 10);
        }// Começa no meio

        public int getWidth() { return largura; }
        public int getHeight() { return comprimento; }

        public Hero getHero() {
            return hero;
        }

        public void setHero(Hero hero) {
            this.hero = hero;
        }

        public boolean isEmpty(Position position) {
            return position.getX() >= 0 && position.getX() < largura &&
                    position.getY() >= 0 && position.getY() < comprimento;
        }
    }