import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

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
            var res = map.entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .reduce(1, (a, b) -> a * b);
            System.out.println(res);
        } catch (FileNotFoundException e) {
            System.err.println("no such file found");
        }
    }
}
