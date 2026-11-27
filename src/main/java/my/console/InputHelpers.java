package my.console;

import java.util.Scanner;

public record InputHelpers(Scanner scanner) {

    public String readRequiredText(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This value is required.");
        }
    }

    public String readOptionalText(String prompt) {
        System.out.println(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : value;
    }

    public int readPositiveInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                //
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
    public Integer readOptionalNullablePositiveInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                return null;
            }
            if (value.equalsIgnoreCase("null")) {
                return null;
            }
            try {
                int number = Integer.parseInt(value);
                if (number > 0) {
                    return number;
                }
            } catch (NumberFormatException ignored) {

            }
            System.out.println("Enter a positive number, 'null' to clear, or leave blank to keep.");
        }
    }

    //

    public String readArtistType() {
        while (true) {
            System.out.println("Enter artist type ('solo' or 'band'):");
            String type = scanner.nextLine().trim().toLowerCase();
            if (type.equals("solo") || type.equals("band")) {
                return type;
            }
            System.out.println("Type must be 'solo' or 'band'.");
        }
    }

    //

    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                //
            }
            System.out.printf("Enter a number from %d to %d.%n", min, max);
        }
    }
}