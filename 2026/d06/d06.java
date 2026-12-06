import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

class d06 {
    static int farthestDistance(int n, Map<Integer, List<Integer>> connections) {
        Set<Integer> seen = new HashSet<>();
        List<Integer[]> queue = new ArrayList<>();
        queue.add(new Integer[] { n, 0 });
        seen.add(n);
        int s = 0;
        while (queue.size() > 0) {
            Integer[] currentPair = queue.removeFirst();
            int current = currentPair[0];
            int step = currentPair[1];
            if (queue.size() == 0) {
                s = step;
            }
            for (var neighbour : connections.get(current)) {
                if (!seen.contains(neighbour)) {
                    queue.add(new Integer[] { neighbour, step + 1 });
                    seen.add(neighbour);
                }
            }
        }

        return s;
    }

    static int bfs(int n, int end, Map<Integer, List<Integer>> connections) {
        Set<Integer> seen = new HashSet<>();
        List<Integer[]> queue = new ArrayList<>();
        queue.add(new Integer[] { n, 0 });
        seen.add(n);
        while (true) {
            Integer[] currentPair = queue.removeFirst();
            int current = currentPair[0];
            int step = currentPair[1];
            if (current == end) {
                return step;
            }
            for (var neighbour : connections.get(current)) {
                if (!seen.contains(neighbour)) {
                    queue.add(new Integer[] { neighbour, step + 1 });
                    seen.add(neighbour);
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("add input file as argument!");
            return;
        }

        List<String> lines = Files.readAllLines(Path.of(args[0]));
        Map<Integer, List<Integer>> connections = new HashMap<>();
        for (String line : lines) {
            String[] tokens = line.split("-");
            int first = Integer.parseInt(tokens[0]);
            List<Integer> connectedTo = List.of(tokens[1].split(",")).stream().map(Integer::parseInt).collect(Collectors.toList());

            var value = connections.getOrDefault(first, new ArrayList<>());
            value.addAll(connectedTo);
            connections.put(first, value);
            for (Integer c : connectedTo) {
                var value2 = connections.getOrDefault(c, new ArrayList<>());
                value2.add(first);
                connections.put(c, value2);
            }
        }

        int size = (int) Math.sqrt(connections.size());
        for (var kv : connections.entrySet()) {
            if (farthestDistance(kv.getKey(), connections) == size - 1) {
                System.out.println(kv.getKey());
                break;
            }
        }

        // part two

        int lookingFor = args[0].equals("input.txt") ? 2026 : 6;
        var fixedPos = new Integer[] { 47, 30 };
        var p = getPos(1, connections);
        int diffRow = fixedPos[0] - p[0];
        int diffCol = fixedPos[1] - p[1];

        var posOfLookingFor = getPos(lookingFor, connections);
        System.out.println(posOfLookingFor[0] + diffRow + "," + (posOfLookingFor[1] + diffCol));
    }

    static Integer[] getPos(int lookingFor, Map<Integer, List<Integer>> connections) {
        Integer[] corners = new Integer[4];
        int foundCorners = 0;
        for (var kv : connections.entrySet()) {
            if (kv.getValue().size() == 2) {
                corners[foundCorners++] = kv.getKey();
            }
        }
        int corner1 = corners[3];
        int corner2 = corners[1];
        int d1 = bfs(corner1, lookingFor, connections);
        int d2 = bfs(corner2, lookingFor, connections);
        int size = (int) Math.sqrt(connections.size());
        int row = (d1 - d2 + (size - 1)) / 2;
        int col = (d1 + d2 - (size - 1)) / 2;

        return new Integer[] { row, col };
    }
}
