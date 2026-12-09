import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Main {
    static void displayGrid(char[][] grid) {
        for (var l : grid) {
            for (var c : l) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

    static Map<Character, Character> getNeighbours(char[][] grid, int i, int j) {
        return Map.of(
                'N', grid[i - 1][j],
                'S', grid[i + 1][j],
                'E', grid[i][j + 1],
                'W', grid[i][j - 1]);
    }

    static enum Connection {
        Open,
        Closed,
        Connected,
    }

    static Map<Character, Connection> getConnections(char[][] grid, int i, int j) {
        Map<Character, Connection> sides = new HashMap<>();
        var neighbours = getNeighbours(grid, i, j);
        var N = neighbours.get('N');
        var S = neighbours.get('S');
        var E = neighbours.get('E');
        var W = neighbours.get('W');
        if (List.of('#', 'L', 'J', '-').contains(N)) {
            sides.put('N', Connection.Closed);
        } else if (List.of('|', '7', 'F').contains(N)) {
            sides.put('N', Connection.Connected);
        } else {
            sides.put('N', Connection.Open);
        }

        if (List.of('#', '7', 'F', '-').contains(S)) {
            sides.put('S', Connection.Closed);
        } else if (List.of('|', 'L', 'J').contains(S)) {
            sides.put('S', Connection.Connected);
        } else {
            sides.put('S', Connection.Open);
        }

        if (List.of('#', '7', 'J', '|').contains(W)) {
            sides.put('W', Connection.Closed);
        } else if (List.of('-', 'L', 'F').contains(W)) {
            sides.put('W', Connection.Connected);
        } else {
            sides.put('W', Connection.Open);
        }

        if (List.of('#', 'F', 'L', '|').contains(E)) {
            sides.put('E', Connection.Closed);
        } else if (List.of('-', 'J', '7').contains(E)) {
            sides.put('E', Connection.Connected);
        } else {
            sides.put('E', Connection.Open);
        }

        return sides;
    }

    static char[][] deduce(char[][] grid) {
        char[][] g = grid.clone();
        for (int i = 1; i < g.length - 1; i++) {
            for (int j = 1; j < g[i].length - 1; j++) {
                var c = g[i][j];
                if (c != '.')
                    continue;

                var connections = getConnections(grid, i, j);
                var N = connections.get('N');
                var S = connections.get('S');
                var E = connections.get('E');
                var W = connections.get('W');

                var closed = connections.values().stream().filter(a -> a == Connection.Closed).count();
                var connected = connections.values().stream().filter(a -> a == Connection.Connected).count();
                if (closed == 2) {
                    if (E != Connection.Closed && S != Connection.Closed) {
                        c = 'F';
                    } else if (W != Connection.Closed && S != Connection.Closed) {
                        c = '7';
                    } else if (E != Connection.Closed && N != Connection.Closed) {
                        c = 'L';
                    } else if (W != Connection.Closed && N != Connection.Closed) {
                        c = 'J';
                    } else if (N != Connection.Closed && S != Connection.Closed) {
                        c = '|';
                    } else if (E != Connection.Closed && W != Connection.Closed) {
                        c = '-';
                    }
                } else if (connected == 2) {
                    if (W == Connection.Connected && S == Connection.Connected) {
                        c = '7';
                    } else if (E == Connection.Connected && S == Connection.Connected) {
                        c = 'F';
                    } else if (W == Connection.Connected && N == Connection.Connected) {
                        c = 'J';
                    } else if (E == Connection.Connected && N == Connection.Connected) {
                        c = 'L';
                    } else if (E == Connection.Connected && W == Connection.Connected) {
                        c = '-';
                    } else if (N == Connection.Connected && S == Connection.Connected) {
                        c = '|';
                    }
                }

                if (g[i][j] != c) {
                    g[i][j] = c;
                    i = 1;
                    j = 1;
                }
            }
        }

        return g;
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("add input file as argument!");
            return;
        }
        List<String> lines = Files.readAllLines(Path.of(args[0]));
        char[][] grid = new char[lines.size() + 2][lines.get(0).length() + 2];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (i == 0 || j == 0 || i == grid.length - 1 || j == grid[i].length - 1) {
                    grid[i][j] = '#';
                } else {
                    grid[i][j] = lines.get(i - 1).toCharArray()[j - 1];
                }
            }
        }

        Map<Character, Integer> factors = Map.of(
                '|', 2,
                '-', 3,
                'F', 5,
                '7', 7,
                'L', 11,
                'J', 13);

        grid = deduce(grid);
        long ms = 0;
        for (int i = 1; i < grid.length - 1; i++)
            for (int j = 1; j < grid[i].length; j++) {
                ms += factors.getOrDefault(grid[i][j], 0) * (1 + i - 1 + (j - 1) * 1000);
            }
        System.out.println(ms);
    }
}
