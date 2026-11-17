package my;

import java.util.Scanner;

public class InputHelpers {
    private static final Scanner scanner = new Scanner(System.in);

    public static String readRequiredText(String prompt) {
        while (true) {
            IO.println(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            IO.println("This value is required.");
        }
    }

    public static String readOptionalText(String prompt) {
        IO.println(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : value;
    }

    public static int readPositiveNumber(String prompt) {
        while (true) {
            IO.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
                //e.printStackTrace();
                // ignore
            }
            IO.println("Enter a valid positive number.");
        }
    }

    public static String readArtistType() {
        while (true) {
            IO.println("Enter artist type ('solo' or 'band'):");
            String type = scanner.nextLine().trim().toLowerCase();
            if (type.equals("solo") || type.equals("band")) {
                return type;
            }
            IO.println("Type must be 'solo' or 'band'.");
        }
    }
}