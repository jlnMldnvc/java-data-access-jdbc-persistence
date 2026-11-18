package my.input_menu;

import java.util.Scanner;

public record InputHelpers(Scanner scanner) {
    //public static final Scanner scanner = new Scanner(System.in);

    public /*static*/ String readRequiredText(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This value is required.");
        }
    }

    public /*static*/ String readOptionalText(String prompt) {
        System.out.println(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : value;
    }

    public /*static*/ int readPositiveInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
                //e.printStackTrace();
            }
            System.out.println("Enter a valid positive number.");
        }
    }

    //

    public Integer readOptionalPositiveInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                return null;
            }
            try {
                int number = Integer.parseInt(value);
                if (number > 0) {
                    return number;
                }
            } catch (NumberFormatException ignored) {
                //
            }
            System.out.println("Enter a valid positive number, or leave blank to keep the current value.");
        }
    }

    //

    public /*static*/ String readArtistType() {
        while (true) {
            System.out.println("Enter artist type ('solo' or 'band'):");
            String type = scanner.nextLine().trim().toLowerCase();
            if (type.equals("solo") || type.equals("band")) {
                return type;
            }
            System.out.println("Type must be 'solo' or 'band'.");
        }
    }
}