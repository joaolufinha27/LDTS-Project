package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Wall;

import java.util.*;

public class Arena {
    private final int width;
    private final int height;
    private int money;
    private int baseHealth = 100;

    private Hero hero;
    private List<Enemy> enemies;
    private List<Tower> towers;
    private List<Wall> walls;

    private Position spawnPosition;
    private Position basePosition;

    //sistema de waves
    private int currentWaveIndex = 0;
    private Queue<Character> spawnQueue = new LinkedList<>();

    // Configuração das Rondas
    private final List<String> waves = Arrays.asList(
            "AA",           // Wave 1: 2 Goblins
            "AAAB",         // Wave 2: 3 Goblins, 1 Orc
            "BBB",          // Wave 3: 3 Orcs
            "BAAAB",        // Wave 4: Misto
            "C"             // Wave 5: Boss
    );

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
        this.money = 100;
        this.hero = new Hero(10, 4);

        this.enemies = new ArrayList<>();
        this.towers = new ArrayList<>();
        this.walls = new ArrayList<>();

        startNextWave(); // Carrega a primeira ronda
    }

    //lógica das waves

    public void startNextWave() {
        if (currentWaveIndex < waves.size()) {
            String pattern = waves.get(currentWaveIndex);
            for (char c : pattern.toCharArray()) {
                spawnQueue.add(c);
            }
            System.out.println("--- WAVE " + (currentWaveIndex + 1) + ": " + pattern + " ---");
            currentWaveIndex++;
        }
    }

    public void spawnNextEnemy() {
        if (spawnPosition == null || spawnQueue.isEmpty()) return;

        char type = spawnQueue.poll();
        Enemy newEnemy = null;

        // FÁBRICA DE MONSTROS (Simples, sem estratégias extra)
        if (type == 'A') {
            newEnemy = new Enemy(spawnPosition.getX(), spawnPosition.getY(), 10, 5, 5, 'A');
        }
        else if (type == 'B') {
            newEnemy = new Enemy(spawnPosition.getX(), spawnPosition.getY(), 30, 15, 10, 'B');
        }
        else if (type == 'C') {
            newEnemy = new Enemy(spawnPosition.getX(), spawnPosition.getY(), 100, 50, 25, 'C');
        }

        if (newEnemy != null) {
            addEnemy(newEnemy);
        }
    }

    public boolean isWaveOver() {
        return spawnQueue.isEmpty() && enemies.isEmpty();
    }

    //BFS(caminho mais curto)
    public Position getNextStep(Position from, Position to) {
        if (from.equals(to) || to == null) return from;

        Queue<Position> queue = new LinkedList<>();
        Map<Position, Position> cameFrom = new HashMap<>();
        Set<Position> visited = new HashSet<>();

        queue.add(from);
        visited.add(from);
        cameFrom.put(from, null);

        while (!queue.isEmpty()) {
            Position current = queue.poll();
            if (current.equals(to)) break;

            for (Position neighbor : getValidNeighbors(current)) {
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                    cameFrom.put(neighbor, current);
                }
            }
        }

        if (!cameFrom.containsKey(to)) return from;

        Position current = to;
        while (cameFrom.get(current) != null && !cameFrom.get(current).equals(from)) {
            current = cameFrom.get(current);
        }
        return current;
    }

    private List<Position> getValidNeighbors(Position p) {
        List<Position> neighbors = new ArrayList<>();
        Position[] candidates = {p.getUp(), p.getDown(), p.getLeft(), p.getRight()};
        for (Position c : candidates) {
            if (isInBounds(c)) {
                if (isEmpty(c) || (basePosition != null && c.equals(basePosition))) {
                    neighbors.add(c);
                }
            }
        }
        return neighbors;
    }

    //getters e setters
    public void setEnemies(List<Enemy> enemies) {
        this.enemies = enemies;
    }

    public List<Enemy> getEnemies() { return enemies; }
    public void addEnemy(Enemy enemy) { enemies.add(enemy); }

    public void moveEnemies() {
        List<Enemy> reachedBase = new ArrayList<>();
        for (Enemy enemy : enemies) {
            enemy.move(this);
            if (basePosition != null && enemy.getPosition().equals(basePosition)) {
                takeDamage(enemy.getDamageToBase());
                reachedBase.add(enemy);
            }
        }
        enemies.removeAll(reachedBase);
    }
    public Position getSpawnPosition() { return spawnPosition; }
    public void setSpawnPosition(Position p) { this.spawnPosition = p; }
    public Position getBasePosition() { return basePosition; }
    public void setBasePosition(Position p) { this.basePosition = p; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getBaseHealth() { return baseHealth; }
    public void takeDamage(int dmg) { baseHealth -= dmg; if(baseHealth<0) baseHealth=0; }
    public int getMoney() { return money; }
    public void setMoney(int m) { this.money = m; }
    public Hero getHero() { return hero; }
    public void setHero(Hero h) { this.hero = h; }
    public List<Tower> getTowers() { return towers; }
    public List<Wall> getWalls() { return walls; }
    public void addWall(Wall w) { walls.add(w); }
    public boolean isInBounds(Position p) { return p.getX()>=0 && p.getX()<width && p.getY()>=0 && p.getY()<height; }
    public Tower getTowerAt(Position p) { for(Tower t : towers) if(t.getPosition().equals(p)) return t; return null; }
    public boolean addTower(Tower tower) {
        if (this.money >= tower.getCost()){ towers.add(tower); money -= tower.getCost(); return true; }
        return false;
    }
    public boolean isEmpty(Position p) {
        for (Wall w : walls) if (w.getPosition().equals(p)) return false;
        for (Tower t : towers) if (t.getPosition().equals(p)) return false;
        return true;
    }
    public void verifyMonsterDeaths() {
        List<Enemy> dead = new ArrayList<>();
        for (Enemy e : enemies) if (e.getHp() <= 0) dead.add(e);
        for (Enemy e : dead) { enemies.remove(e); this.money += e.getReward(); }
    }
}