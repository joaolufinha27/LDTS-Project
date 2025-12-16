package pt.up.fe.ldts.model.game.elements;

import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Enemy extends Element{
    private int hp;
    //valor base : cada inimigo dá 40 moedas
    private int reward;
    private int damageToBase;
    private Position lastPosition;
    private char symbol; // A, B, C

    public Enemy(int x,int y,int hp,int reward,int damageToBase,char symbol){
        super(x,y);
        this.hp = hp;
        this.reward = reward;
        this.damageToBase = damageToBase;
        this.symbol = symbol;
        this.lastPosition = null;
    }

    public int getHp(){
        return hp;
    }

    //novo méthod que o teste exigiu - ataque-torre-inimigo
    //damos a capacidade ao inimigo de sofrer dano -> "perder hp"
    public void decreaseHealth(int damage) {
        this.hp -= damage;
    }

    //method adicionado para o sistema de economia
    public int getReward() {
        return reward;
    }

    public int getDamageToBase(){return damageToBase;}

    public char getSymbol() { return symbol; }

    //lógica simples: andar para a esquerda
    //mais tarde, podemos mudar isto para seguir um caminho complexo
    public void move(Arena arena) {
        Position target = arena.getBasePosition();

        if (target != null) {
            // Usa o novo GPS da Arena
            Position nextStep = arena.getNextStep(getPosition(), target);
            setPosition(nextStep);
        }
    }
    private void checkMove(Position pos, Arena arena, List<Position> possibleMoves) {
        // Só adiciona à lista se:
        // For um espaço vazio
        // Não for a posição de onde acabou de vir (lastPosition)
        if (arena.isEmpty(pos)) {
            if (lastPosition == null || !pos.equals(lastPosition)) {
                    possibleMoves.add(pos);
            }
        }
    }
}

