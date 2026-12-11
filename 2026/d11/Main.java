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
        long acc = 2026;
        for (var line : lines) {
            String[] tokens = line.replace("acc = ", "").split(" if ");
            String instruction = tokens[0];
            String condition = tokens.length > 1 ? tokens[1] : String.valueOf("");
            String[] instructionTokens = instruction.split(" ");
            String left = instructionTokens[0];
            String operator = instructionTokens[1];
            String right = instructionTokens[2];
            if (!condition.isEmpty()) {
                String[] condTokens = condition.split(" ");
                String condLeft = condTokens[0];
                String condOperator = condTokens[1];
                String condRight = condTokens[2];
                if (condLeft.equals("acc")) {
                    if (condOperator.equals("<")) {
                        if (acc >= Long.parseLong(condRight))
                            continue;
                    } else if (condOperator.equals(">")) {
                        if (acc <= Long.parseLong(condRight))
                            continue;
                    }
                }
            }
            if (operator.equals("-")) {
                if (left.equals("acc")) {
                    acc = acc - Long.parseLong(right);
                } else {
                    acc = Long.parseLong(left) - acc;
                }
            } else {
                if (left.equals("acc")) {
                    acc = acc + Long.parseLong(right);
                } else {
                    acc = acc + Long.parseLong(left);
                }
            }
        }
        System.out.println(acc);
    }
}
