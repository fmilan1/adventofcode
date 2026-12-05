import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class d05 {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("add input file as argument!");
            return;
        }
        List<String> lines = Files.readAllLines(Path.of(args[0]));

        Set<Integer> numbers = new HashSet<>();
        List<String> buttonTokens = List.of(String.valueOf(lines.get(0)).replace("[", "").replace("]", "").split(" "));
        for (int i = 0; i < 1000; i++) {
            List<String> usedButtons = new ArrayList<>();
            String strI = String.format("%03d", i);
            for (int k = 0; k < 3; k++) {
                for (int l = 1; l <= buttonTokens.size(); l++) {
                    if (strI.charAt(k) == Character.forDigit(l, 10)) {
                        usedButtons.add(buttonTokens.get(l - 1));
                    }
                }
            }
            int n = 0;
            for (var b : usedButtons) {
                if (b.contains("*")) {
                    n *= Integer.parseInt(b.replace("*", ""));
                } else if (b.contains("/")) {
                    n /= Integer.parseInt(b.replace("/", ""));
                } else if (b.contains("->")) {
                    String strN = String.valueOf(n);
                    String[] tokens = b.split("->");
                    strN = strN.replace(tokens[0], tokens[1]);
                    n = Integer.parseInt(strN);
                } else if (b.contains("oct")) {
                    n = Integer.parseInt(Long.toOctalString(n));
                } else if (b.contains("bksp")) {
                    n /= 10;
                } else {
                    n *= 10;
                    n += Integer.parseInt(b);
                }
            }
            numbers.add(n);
        }
        System.out.println(numbers.stream().reduce(0, Integer::sum));
    }
}
