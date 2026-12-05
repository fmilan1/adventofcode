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
        Map<String, Integer[]> shortest = new HashMap<>();
        for (String barcode : lines) {
            foo(barcode, shortest);
        }
        int sum = 0;
        for (var kv : shortest.entrySet()) {
            sum += kv.getValue()[0] * kv.getValue()[1];
        }
        System.out.println(sum);

        String longBarcode = String.join("\n", lines);
        longBarcode = longBarcode.replace("\n", "");
        foo2(longBarcode);
    }

    static void foo2(String barcode) {
        barcode = barcode.replace("?", ".");
        String goodPattern = "";
        for (int i = 1; i < barcode.length(); i++) {
            String pattern = barcode.substring(0, i);
            String replaced = barcode.replaceFirst(pattern, "");
            int j = 0;
            int k = 0;
            boolean good = true;
            while (good) {
                if (pattern.charAt(j) == '.' || replaced.charAt(k) == '.' || pattern.charAt(j) == replaced.charAt(k)) {
                    j++;
                    j %= pattern.length();
                    k++;
                    if (k >= replaced.length()) {
                        break;
                    }
                } else {
                    good = false;
                }
            }
            if (good) {
                goodPattern = String.valueOf(pattern);
                break;
            }
        }
        System.out.println(goodPattern.length());
    }

    static void foo(String barcode, Map<String, Integer[]> shortest) {
        long questionMarks = barcode.chars().filter(c -> c == '?').count();
        if (questionMarks == barcode.length() || questionMarks + 1 == barcode.length()) {
            shortest.computeIfPresent(barcode, (k, v) -> new Integer[] { v[0], v[1] + 1 });
            shortest.putIfAbsent(barcode, new Integer[] { 1, 1 });
        } else {
            if (shortest.containsKey(barcode)) {
                shortest.compute(barcode, (k, v) -> new Integer[] { v[0], v[1] + 1 });
                return;
            }
            Character[] charsRequired = barcode.chars().filter(c -> c != '?').mapToObj(e -> (char) e)
                    .collect(Collectors.toCollection(HashSet::new)).toArray(Character[]::new);
            String newBarcode = String.valueOf(barcode);

            List<String> newBarcodes = new ArrayList<>();
            backtrack(newBarcode, charsRequired, 0, newBarcodes);
            for (String b : newBarcodes) {
                var res = getValidPattern(b);
                if (shortest.getOrDefault(barcode, new Integer[] { Integer.MAX_VALUE, 1 })[0] > res
                        .length()) {
                    shortest.put(barcode, new Integer[] { res.length(), 1 });
                }
            }
        }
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
