import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class d03 {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("add input file as argument");
            return;
        }

        List<String> lines = Files.readAllLines(Path.of(args[0]));
        char[][] map = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            map[i] = lines.get(i).toCharArray();
        }

        int sqaures = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j] == '#') {
                    int steps = 1;
                    while (i + steps < map.length && j + steps < map[i].length) {
                        if (map[i][j + steps] == '#' && map[i + steps][j] == '#' && map[i + steps][j + steps] == '#') {
                            sqaures++;
                        }
                        steps++;
                    }
                }
            }
        }
        System.out.println(sqaures);

        int sqaures2 = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j] == '#') {
                    int di = 0;
                    int dj = 1;
                    while (i + di < map.length && j + dj < map[i].length) {
                        if (i + di >= map.length || j + dj > map[i].length || i + dj >= map.length || j - di < 0 || i + dj + di >= map.length || j - di + dj < 0) {
                        } else if (map[i + di][j + dj] == '#' && map[i + dj][j - di] == '#'
                                && map[i + dj + di][j - di + dj] == '#') {
                            sqaures2++;
                        }
                        dj++;
                        if (j + dj >= map[i].length) {
                            dj = 1;
                            di++;
                        }
                    }
                }
            }
        }
        System.out.println(sqaures2);
    }
}
