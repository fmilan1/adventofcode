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
    }
}
