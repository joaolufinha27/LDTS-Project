package pt.up.fe.ldts.model.game.arena;

import pt.up.fe.ldts.model.game.elements.Enemy;
import pt.up.fe.ldts.model.game.elements.Hero;
import pt.up.fe.ldts.model.game.elements.Wall;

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
                if (c == 'H') arena.setHero(new Hero(x, y));
                if (c == 'E') arena.addEnemy(new Enemy(x, y));
                if (c == '#') arena.addWall(new Wall(x, y));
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