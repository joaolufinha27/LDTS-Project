package pt.up.fe.ldts.model.game.elements;

import pt.up.fe.ldts.model.Position;

public class Enemy extends Element{
    private int hp;

    public Enemy(int x,int y){
        super(x,y);
        this.hp = 100;
    }
    private int getHp(){
        return hp;
    }
}
