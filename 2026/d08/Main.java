import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class Main {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("add input file as argument!");
            return;
        }

        List<String> lines = Files.readAllLines(Path.of(args[0]));
        String seed = lines.get(0).split(" ")[1];
        int start = Integer.parseInt(lines.get(1).split(" ")[2]);
        int length = Integer.parseInt(lines.get(2).split(" ")[2]);

        String longStr = extend(seed, 1, 0, start, length);
        System.out.println(longStr.substring(start - 1, start + length - 1));
    }

    static String extend(String str, int step, int j, int start, int length) {
        if (str.length() >= start + length) {
            return str;
        }
        String tmp = String.valueOf(str);
        for (int i = step - 1; i >= 0; i--) {
            tmp = tmp + tmp.charAt(i + j);
        }
        return extend(tmp, step + 1, j + 1, start, length);
    }
}
