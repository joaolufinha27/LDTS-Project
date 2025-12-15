package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Wall;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final int width;
    private final int height;
    private int money; //saldo do user para construir torres, por exemplo
    private int baseHealth = 100;

    private Hero hero;

    private List<Enemy> enemies;
    private List<Tower> towers;
    private List<Wall> walls;

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
        this.money = 200; //vamos começar o nosso jogo com 100 moedas

        //criar o Herói no centro
        this.hero = new Hero(10, 10);

        //iniciar as listas vazias (senão dá erro ao tentar adicionar inimigos)
        this.enemies = new ArrayList<>();
        this.towers = new ArrayList<>();
        this.walls = new ArrayList<>();

        // ADICIONADO TEMPORARIAMENTE
        this.enemies.add(new Enemy(30, 10)); //cria um inimigo na posição (30, 10)
        this.enemies.add(new Enemy(35, 12)); //cria outro
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getBaseHealth() {return baseHealth;}

    public void takeDamage(int damage) {
        this.baseHealth -= damage;
        if (this.baseHealth < 0) this.baseHealth = 0;
        System.out.println("Base atacada! Vida restante: " + baseHealth);
    }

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

    //method addTower modificado para o sistema de economia funcionar
    //agora apenas construímos uma torre se tivermos dinheiro suficiente
    public boolean addTower(Tower tower) {
        if (this.money >= tower.getCost()){
            this.towers.add(tower);
            this.money -= tower.getCost(); //tiramos ao saldo do user o custo da torre
            return true;
        }
        return false;
    }

    public List<Wall> getWalls() { return walls; }
    public void setWalls(List<Wall> walls) { this.walls = walls; }
    public void addWall(Wall wall) { walls.add(wall); }

    public boolean isEmpty(Position position) {
        if (!isInBounds(position)) return false;

        // 2. Verifica PAREDES (CRUCIAL para os inimigos seguirem a estrada)
        for (Wall wall : walls) {
            if (wall.getPosition().equals(position)) return false;
        }

        // 3. Verifica TORRES
        for (Tower tower : towers) {
            if (tower.getPosition().equals(position)) return false;
        }

        return true;
    }
    public boolean isInBounds(Position position) {
        return position.getX() >= 0 && position.getX() < width &&
                position.getY() >= 0 && position.getY() < height;
    }

    public boolean isOccupied(Position position){
        for(Tower tower:towers){
            if(tower.getPosition().equals(position)){
                return true;
            }
        }
        for (Wall wall : walls) {
            if (wall.getPosition().equals(position)) return true;
        }
        return false;
    }

    // lógica nova para detetar a morte dos inimigos
    public void verifyMonsterDeaths() {
        //identificar todos os inimigos que morreram
        List<Enemy> deadEnemies = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy.getHp() <= 0) {
                deadEnemies.add(enemy);
            }
        }
        // 2. Processar o dinheiro e remover da lista principal
        for (Enemy enemy : deadEnemies) {
            enemies.remove(enemy);
            processEnemyKill(enemy);
        }
    }

    //méthods adicionados para o bom funcionamento do sistema de economia
    //---------------------------------------------------------------------//
    public int getMoney() { return money; }
    public void setMoney(int money) { this.money = money; }
    //este method é chamado quando um inimigo morre
    public void processEnemyKill(Enemy enemy) {
        this.money += enemy.getReward();
    }
    //----------------------------------------------------------------------//

    //para comandar o movimento dos inimifos
    //utilizado para a feature do movimento dos inimigos
    public void moveEnemies() {
        List<Enemy> enemiesReachedBase = new ArrayList<>();

        for (Enemy enemy : enemies) {
            enemy.move(this);

            // EXEMPLO: Se o inimigo chegar à posição do Herói (Base)
            if (enemy.getPosition().equals(hero.getPosition())) {
                takeDamage(enemy.getDamageToBase()); // Base sofre dano
                enemiesReachedBase.add(enemy);       // Marca inimigo para morrer
                System.out.println("Inimigo atingiu a base!");
            }
        }

        // Remove os inimigos que se "suicidaram" contra a base
        enemies.removeAll(enemiesReachedBase);
    }
}