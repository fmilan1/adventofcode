import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Main {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("add input file as argument!");
            return;
        }

        List<String> lines = Files.readAllLines(Path.of(args[0]));
        Map<String, Integer[]> coords = new HashMap<>();

        Set<String> points = new HashSet<>();
        for (var line : lines) {
            points.add(line.split(" ")[0]);
        }

        Map<String, String[]> needs = new HashMap<>();
        for (int i = 0; i < lines.size(); i++) {
            var line = lines.get(i);
            var tokens = line.split(" ");
            if (line.contains("from")) {
                if (!points.contains(tokens[4])) {
                    continue;
                }
                needs.put(tokens[0], new String[] { String.valueOf(tokens[4] + ":" + tokens[2]) });
            } else if (line.contains("between")) {
                if (!points.contains(tokens[3]) || !points.contains(tokens[5])) {
                    continue;
                }
                needs.put(tokens[0], new String[] { tokens[3], tokens[5] });
            } else {
                coords.put(tokens[0], new Integer[] {
                        Integer.parseInt(tokens[3].split(",")[0]),
                        Integer.parseInt(tokens[3].split(",")[1])
                });
            }
        }

        var shovel = foo("SHOVEL", coords, needs);
        System.out.println(shovel[0] + "," + shovel[1]);
    }

    static Integer[] foo(String point, Map<String, Integer[]> coords, Map<String, String[]> needs) {

        if (coords.containsKey(point)) {
            return coords.get(point);
        }

        String[] needed = needs.get(point);
        if (needed.length == 2) { // between
            var c1 = foo(needed[0], coords, needs);
            var c2 = foo(needed[1], coords, needs);
            return new Integer[] {
                    (c1[0] + c2[0]) / 2,
                    (c1[1] + c2[1]) / 2
            };
        } else { // from
            String fromPoint = needs.get(point)[0];
            String[] diffCoords = fromPoint.split(":")[1].split(",");
            Integer[] diff = new Integer[] {
                    Integer.parseInt(diffCoords[0]),
                    Integer.parseInt(diffCoords[1])
            };
            var c = foo(fromPoint.split(":")[0], coords, needs);
            return new Integer[] {
                    c[0] + diff[0],
                    c[1] + diff[1]
            };
        }
    }
}
