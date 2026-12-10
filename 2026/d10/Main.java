import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

class Main {
    static char[][] toCharArr(List<String> list) {
        char[][] res = new char[list.size()][];
        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i).toCharArray();
        }

        return res;
    }

    static List<List<Integer>> getNeighbours(char[][] grid, int i, int j) {
        List<List<Integer>> ns = new ArrayList<>();
        if (i - 1 >= 0 && grid[i - 1][j] != '#')
            ns.add(List.of(i - 1, j));
        if (i + 1 < grid.length && grid[i + 1][j] != '#')
            ns.add(List.of(i + 1, j));
        if (j - 1 >= 0 && grid[i][j - 1] != '#')
            ns.add(List.of(i, j - 1));
        if (j + 1 < grid[i].length && grid[i][j + 1] != '#')
            ns.add(List.of(i, j + 1));

        return ns;
    }

    static int bfs(char[][] grid, int startI, int startJ) {
        Queue<List<Integer>> queue = new ArrayDeque<>();
        queue.add(List.of(startI, startJ, 0));
        Set<List<Integer>> seen = new HashSet<>();

        while (true) {
            var current = queue.poll();
            var currentI = current.get(0);
            var currentJ = current.get(1);
            var currentStep = current.get(2);
            if (grid[currentI][currentJ] == 'S') {
                return currentStep;
            }
            for (var n : getNeighbours(grid, currentI, currentJ)) {
                if (!seen.contains(n)) {
                    queue.add(List.of(n.get(0), n.get(1), currentStep + 1));
                    seen.add(n);
                }
            }
        }
    }

    static List<List<Integer>> getRobotsPositions(char[][] grid) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '@') {
                    res.add(List.of(i, j));
                }
            }
        }

        return res;
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("add input file as argument!");
            return;
        }
        List<String> lines = Files.readAllLines(Path.of(args[0]));
        List<List<String>> regions = new ArrayList<>();
        List<String> region = new ArrayList<>();
        for (var line : lines) {
            if (line.isEmpty()) {
                regions.add(region);
                region = new ArrayList<>();
                continue;
            }
            region.add(line);
        }
        regions.add(region);

        long res = 1;
        for (var r : regions) {
            var arr = toCharArr(r);
            List<List<Integer>> robotsPositions = getRobotsPositions(arr);
            int sum = 0;
            for (var pos : robotsPositions) {
                sum += bfs(arr, pos.get(0), pos.get(1));
            }
            res *= sum;
        }
        System.out.println(res);
    }
}
