package rpg.util;

import java.io.IOException;
import java.util.Scanner;

public class Input {
    public static final Scanner SC = new Scanner(System.in);
    private static boolean keyMode = System.getProperty("os.name").startsWith("Windows") && System.console() != null;

    public static int readInt() {
        System.out.flush();
        int value = keyMode ? readKey() : readLineInt();
        clear();
        return value;
    }

    public static String readLine() {
        return SC.nextLine().trim();
    }

    public static void clear() {
        if (!keyMode) return;
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (IOException | InterruptedException e) {
            keyMode = false;
        }
    }

    private static int readKey() {
        try {
            int code = new ProcessBuilder("cmd", "/c", "choice /n /c 0123456789").inheritIO().start().waitFor();
            if (code >= 1 && code <= 10) return code - 1;
        } catch (IOException | InterruptedException e) {
        }
        keyMode = false;
        return readLineInt();
    }

    private static int readLineInt() {
        try {
            return Integer.parseInt(SC.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
