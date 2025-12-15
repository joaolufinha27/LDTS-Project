package pt.up.fe.ldts.model.game.elements;

import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.strategies.AttackStrategy;
import pt.up.fe.ldts.model.game.elements.strategies.SimpleAttackStrategy;

public class Tower extends Element {
    private int cost = 50;

    // "cérebro" de ataque
    private AttackStrategy strategy;

    public Tower(int x, int y) {
        super(x, y);
        // Por defeito, a torre nasce com a estratégia "Simples" (Tiro Normal)
        this.strategy = new SimpleAttackStrategy();
    }

    // Permite transformar a torre (ex: de Normal para Sniper)
    public void setStrategy(AttackStrategy strategy) {
        this.strategy = strategy;
    }

    // A Torre já não ataca sozinha. Ela pede à estratégia para atacar.
    public void executeStrategy(Arena arena) {
        this.strategy.execute(this, arena);
    }

    public int getCost() {
        return cost;
    }
}