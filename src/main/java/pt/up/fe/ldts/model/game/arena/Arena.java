package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.Position;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Tower;
import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Wall;

import java.util.*; // <-- Adicionado para suportar Map, Queue, Set, Arrays

public class Arena {
    private final int width;
    private final int height;
    private int money; //saldo do user para construir torres, por exemplo
    private int baseHealth = 100;

    private Hero hero;

    private List<Enemy> enemies;
    private List<Tower> towers;
    private List<Wall> walls;

    // --- VARIÁVEIS PARA WAVES E CAMINHO ---
    private Position spawnPosition; // Onde nascem (S)
    private Position basePosition;  // Onde atacam (V)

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
    // ------------------------------------

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
        this.money = 200; //vamos começar o nosso jogo com 200 moedas (Valor do amigo)

        //criar o Herói no centro
        this.hero = new Hero(10, 4); // Mantive (10, 10) do teu amigo

        //iniciar as listas vazias (senão dá erro ao tentar adicionar inimigos)
        this.enemies = new ArrayList<>();
        this.towers = new ArrayList<>();
        this.walls = new ArrayList<>();

        // ADICIONADO TEMPORARIAMENTE - Removido, pois a spawn logic fará isso
        // APAGAR LINHAS ANTIGAS DE TESTE (como enemies.add(new Enemy...))

        // Inicia a primeira wave
        startNextWave();
    }

    // --- LÓGICA DE WAVES (Adicionada) ---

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

        // FÁBRICA DE MONSTROS (Simples)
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
    // ------------------------------------

    // --- BFS (Caminho mais curto - Adicionado) ---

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
                // Monstro pode andar se o espaço estiver vazio OU se for a Base (V)
                if (isEmpty(c) || (basePosition != null && c.equals(basePosition))) {
                    neighbors.add(c);
                }
            }
        }
        return neighbors;
    }
    // -------------------------------------------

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

    // --- Adicionada posição da Torre para o Controller/Viewer ---
    public Tower getTowerAt(Position p) {
        for(Tower t : towers) if(t.getPosition().equals(p)) return t;
        return null;
    }
    // --------------------------------------------------------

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

            // CORRIGIDO: Deve verificar se chegou à basePosition (V), não ao hero.getPosition()
            if (basePosition != null && enemy.getPosition().equals(basePosition)) {
                takeDamage(enemy.getDamageToBase()); // Base sofre dano
                enemiesReachedBase.add(enemy);       // Marca inimigo para morrer
                System.out.println("Inimigo atingiu a base!");
            }
        }

        // Remove os inimigos que se "suicidaram" contra a base
        enemies.removeAll(enemiesReachedBase);
    }

    // --- Getters e Setters para Spawn/Base (Adicionados) ---
    public Position getSpawnPosition() { return spawnPosition; }
    public void setSpawnPosition(Position p) { this.spawnPosition = p; }
    public Position getBasePosition() { return basePosition; }
    public void setBasePosition(Position p) { this.basePosition = p; }
    // ----------------------------------------------------
}