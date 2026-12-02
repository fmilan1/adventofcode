import java.io.File;
import java.io.FileNotFoundException;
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
                    pos++;
                    if (pos >= waypoints.length()) {
                        pos %= waypoints.length();
                        repeats++;
                    }
                } while (waypoints.charAt(pos) != program.charAt(i));
            }
            System.out.println(repeats * waypoints.length() + pos);
        } catch (FileNotFoundException e) {
            System.err.println("no such file found: " + args[0]);
        }
    }
}
