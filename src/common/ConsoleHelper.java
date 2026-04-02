package common;

import java.util.Scanner;

public final class ConsoleHelper {
    private ConsoleHelper() {
        // Prevent creating utility class objects.
    }

    public static String prompt(Scanner scanner, String message, String defaultValue) {
        System.out.print(message + " [" + defaultValue + "]: ");
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }

    public static int promptInt(Scanner scanner, String message, int defaultValue) {
        System.out.print(message + " [" + defaultValue + "]: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            return defaultValue;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            System.out.println("Gia tri khong hop le. Su dung gia tri mac dinh.");
            return defaultValue;
        }
    }
}
