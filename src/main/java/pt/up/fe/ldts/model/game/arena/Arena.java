package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Enemy;

import java.util.ArrayList; // <--- Não te esqueças disto para as listas
import java.util.List;

public class Arena {
    private final int width;
    private final int height;

    private Hero hero;

    private List<Enemy> enemies;
    private List<Tower> towers;

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;

        // Criar o Herói no centro
        this.hero = new Hero(10, 10);

        // Iniciar as listas vazias (senão dá erro ao tentar adicionar inimigos)
        this.enemies = new ArrayList<>();
        this.towers = new ArrayList<>();
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public Hero getHero() {
        return hero;
    }

    public void setHero(Hero hero) {
        this.hero = hero;
    }

    //getters e setters necessários para o teste morte-inimigo
    public void setEnemies(List<Enemy> enemies) { this.enemies = enemies; }
    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<Tower> getTowers() {
        return towers;
    }

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }

    public void addTower(Tower tower) {
        towers.add(tower);
    }

    public boolean isEmpty(Position position) {
        return position.getX() >= 0 && position.getX() < width &&
                position.getY() >= 0 && position.getY() < height;
    }

    public boolean isOccupied(Position position){
        for(Tower tower:towers){
            if(tower.getPosition().equals(position)){
                return true;
            }
        }
        return false;
    }

    // lógica nova para detetar a morte dos inimigos
    public void verifyMonsterDeaths() {
        //remove da lista todos os inimigos cujo hp <= 0
        enemies.removeIf(enemy -> enemy.getHp() <= 0);
    }

}