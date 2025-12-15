package pt.up.fe.ldts.model.game.elements;

import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.arena.Arena;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Enemy extends Element{
    private int hp;
    //valor base : cada inimigo dá 40 moedas
    private int reward = 40;
    private int damageToBase = 10;
    private Position lastPosition;

    public Enemy(int x,int y){
        super(x,y);
        this.hp = 100;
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

    //lógica simples: andar para a esquerda
    //mais tarde, podemos mudar isto para seguir um caminho complexo
    public void move(Arena arena) {
        Position current = getPosition();
        List<Position> possibleMoves = new ArrayList<>();

        // Tenta ver as 4 direções possíveis
        checkMove(current.getUp(), arena, possibleMoves);
        checkMove(current.getDown(), arena, possibleMoves);
        checkMove(current.getLeft(), arena, possibleMoves);
        checkMove(current.getRight(), arena, possibleMoves);

        // Se houver caminhos válidos, escolhe um
        if (!possibleMoves.isEmpty()) {
            Random random = new Random();
            // Escolhe aleatoriamente (útil se houver bifurcações)
            Position next = possibleMoves.get(random.nextInt(possibleMoves.size()));

            this.lastPosition = current; // Atualiza o histórico
            this.setPosition(next);      // Move-se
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

