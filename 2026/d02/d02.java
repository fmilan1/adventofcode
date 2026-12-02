import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class d02 {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("add input file as argument");
            return;
        }

        String waypoints = "roygbv";
        try {
            Scanner sc = new Scanner(new File(args[0]));
            String program = sc.nextLine();
            sc.close();

            int pos = 0;
            int repeats = 0;
            for (int i = 0; i < program.length(); i++) {
                do {
                    if (++pos >= waypoints.length()) {
                        pos %= waypoints.length();
                        repeats++;
                    }
                } while (waypoints.charAt(pos) != program.charAt(i));
            }
            System.out.println(repeats * waypoints.length() + pos);

            // -----------
            // second part
            // -----------

            Map<Character, Integer> instructions = new HashMap<>();
            for (int i = 0; i < program.length(); i++) {
                instructions.computeIfAbsent(program.charAt(i), v -> 0);
                instructions.computeIfPresent(program.charAt(i), (k, v) -> v + 1);
            }

            pos = 0;
            int steps = 0;
            while (true) {
                while (!instructions.containsKey(waypoints.charAt(pos))) {
                    pos--;
                    steps--;
                    instructions.computeIfPresent(waypoints.charAt(pos), (k, v) -> v - 1);
                }
                steps += instructions.get(waypoints.charAt(pos)) * waypoints.length();
                instructions.compute(waypoints.charAt(pos), (k, v) -> 0);
                if (instructions.values().stream().mapToInt(Integer::intValue).sum() == 0) {
                    break;
                }
                if (--pos < 0) {
                    pos = waypoints.length() - 1;
                }
                instructions.computeIfPresent(waypoints.charAt(pos), (k, v) -> v - 1);
                steps += 5;
            }
            System.out.println(steps);
        } catch (FileNotFoundException e) {
            System.err.println("no such file found: " + args[0]);
        }
    }
}
