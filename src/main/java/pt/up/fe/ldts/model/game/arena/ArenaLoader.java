package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Wall;
import pt.up.fe.ldts.model.Position;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ArenaLoader {

    public Arena createArenaFromFile(String fileName) throws IOException {
        URL resource = getClass().getClassLoader().getResource(fileName);
        if (resource == null) throw new IOException("Resource not found: " + fileName);

        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));
        List<String> lines = readLines(br);

        int width = lines.get(0).length();
        int height = lines.size();

        Arena arena = new Arena(width, height);

        for (int y = 0; y < height; y++) {
            String line = lines.get(y);
            for (int x = 0; x < width; x++) {
                char c = line.charAt(x);
                if (c == 'H') {
                    arena.setHero(new Hero(x, y));
                }
                else if (c == '#') {
                    arena.addWall(new Wall(x, y));
                }
                else if (c == 'A') {
                    // Goblin: 10 HP, 5 Ouro, Tira 1 Vida, Símbolo 'A'
                    arena.addEnemy(new Enemy(x, y, 10, 5, 5, 'A'));
                }
                else if (c == 'B') {
                    // Ogre: 30 HP, 15 Ouro, Tira 2 Vidas, Símbolo 'B'
                    arena.addEnemy(new Enemy(x, y, 30, 15, 10, 'B'));
                }
                else if (c == 'C') {
                    // Chefe Golem: 80 HP, 30 Ouro, Tira 5 Vidas, Símbolo 'C'
                    arena.addEnemy(new Enemy(x, y, 80, 30, 25, 'C'));
                }
                else if (c == 'S') {
                    arena.setSpawnPosition(new Position(x, y));
                }
                else if (c == 'V') {
                    arena.setBasePosition(new Position(x, y));
                }
            }
        }
        return arena;
    }

    private List<String> readLines(BufferedReader br) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String line; (line = br.readLine()) != null; )
            lines.add(line);
        return lines;
    }
}