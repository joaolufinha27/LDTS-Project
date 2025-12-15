package pt.up.fe.ldts.model.game.elements.strategies;

import pt.up.fe.ldts.model.game.arena.Arena;
import pt.up.fe.ldts.model.game.elements.Tower;

public interface AttackStrategy {
    void execute(Tower tower, Arena arena);
}
