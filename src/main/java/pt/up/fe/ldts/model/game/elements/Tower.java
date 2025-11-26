package pt.up.fe.ldts.model.game.elements;

import pt.up.fe.ldts.model.Position;

public class Tower extends Element {
    private int damage = 34; // definimos um dano base
    private int cost = 50; //definimos um custo base da torre

    public Tower(int x,int y){
        super(x,y);
    }

    //novo méthod que o teste exigiu - ataque-torre-inimigo
    public void attack(Enemy enemy) {
        //a lógica de interação
        enemy.decreaseHealth(this.damage);
    }

    //method adicionado para o sistema de economia
    public int getCost(){
        return cost;
    }
}
