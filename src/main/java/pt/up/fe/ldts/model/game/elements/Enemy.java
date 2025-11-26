package pt.up.fe.ldts.model.game.elements;

import pt.up.fe.ldts.model.Position;

public class Enemy extends Element{
    private int hp;
    //valor base : cada inimigo dá 10 moedas
    private int reward = 10;

    public Enemy(int x,int y){
        super(x,y);
        this.hp = 100;
    }

    //meireles:mudei para public para ser acessível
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

    //lógica simples: andar para a esquerda
    //mais tarde, podemos mudar isto para seguir um caminho complexo
    public void move() {
        Position current = getPosition();
        setPosition(new Position(current.getX() - 1, current.getY()));
    }
}
