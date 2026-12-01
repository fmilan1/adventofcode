import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class d01 {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("add input file as argument");
            return;
        }

        try {
            Scanner sc = new Scanner(new File(args[0]));
            Map<Integer, Integer> map = new HashMap<>();
            while (sc.hasNextLine()) {
                int n = Integer.parseInt(sc.nextLine());
                map.computeIfAbsent(n, v -> 0);
                map.computeIfPresent(n, (k, v) -> v + 1);
            }
            sc.close();
            var res1 = map.entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .reduce(1, (a, b) -> a * b);
            System.out.println(res1);

            var res2 = map.entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByValue())
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .reduce(1, (a, b) -> a * b);
            System.out.println(res2);
        } catch (FileNotFoundException e) {
            System.err.println("no such file found");
        }
    }
}
