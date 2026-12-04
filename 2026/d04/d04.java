import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class d04 {
    private static String replaceCharAtIdx(String str, char c, int idx) {
        return str.substring(0, idx) + c + str.substring(idx + 1);
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("add input file as argument!");
            return;
        }
        List<String> lines = Files.readAllLines(Path.of(args[0]));
        int sum = 0;
        Map<String, String> shortest = new HashMap<>();
        for (String barcode : lines) {
            long questionMarks = barcode.chars().filter(c -> c == '?').count();
            if (questionMarks == barcode.length() || questionMarks + 1 == barcode.length()) {
                sum++;
            } else {
                if (shortest.containsKey(barcode)) {
                    sum += shortest.get(barcode).length();
                }
                Character[] charsRequired = barcode.chars().filter(c -> c != '?').mapToObj(e -> (char) e)
                        .collect(Collectors.toCollection(HashSet::new)).toArray(Character[]::new);
                String newBarcode = String.valueOf(barcode);

                List<String> newBarcodes = new ArrayList<>();
                backtrack(newBarcode, charsRequired, 0, newBarcodes);
                for (String b : newBarcodes) {
                    var res = getValidPattern(b);
                    if (shortest.getOrDefault(barcode, new String(new char[barcode.length() + 1])).length() > res
                            .length()) {
                        shortest.put(barcode, res);
                    }
                }
            }
        }
        System.out.println(sum + shortest.values().stream().mapToInt(String::length).sum());
    }

    static String getValidPattern(String barcode) {
        for (int i = 1; i < barcode.length(); i++) {
            String pattern = barcode.substring(0, i);
            String replaced = barcode.replace(pattern, ".");
            while (replaced.startsWith(".")) {
                replaced = replaced.replaceFirst(".", "");
            }
            if (pattern.startsWith(replaced)) {
                return pattern;
            }
        }
        return barcode;
    }

    static void backtrack(String newBarcode, Character[] chars, int i, List<String> results) {
        if (i >= newBarcode.length()) {
            results.add(newBarcode);
            return;
        }
        if (newBarcode.charAt(i) != '?') {
            backtrack(newBarcode, chars, i + 1, results);
            return;
        }
        for (Character c : chars) {
            backtrack(replaceCharAtIdx(newBarcode, c, i), chars, i + 1, results);
        }
        newBarcode = replaceCharAtIdx(newBarcode, '?', i);
    }
}
