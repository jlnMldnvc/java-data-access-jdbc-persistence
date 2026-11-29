package console;

import model.ArtistType;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public record ConsoleIO(Scanner scanner) {

    public String readRequiredText(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty())
                return value;
            else
                System.out.println("This value is required.");
        }
    }

    public String readOptionalText(String prompt) {
        System.out.println(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : value;
    }

    /*public int readPositiveInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0)                    return value;

            } catch (NumberFormatException ignored) {                //            }
            System.out.println("Enter a valid positive number.");
        }
    }*/

    /*public Integer readOptionalPositiveInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = scanner.nextLine().trim();
            if (value.isEmpty())                return null;
            try {
                int number = Integer.parseInt(value);
                if (number > 0) {                    return number;                }
            } catch (NumberFormatException ignored) {                //            }
            System.out.println("Enter a valid positive number, or leave blank to keep the current value.");
        }
    }*/

    /*public String readArtistType() {
        while (true) {
            String type = scanner.nextLine().trim().toLowerCase();
            if (type.equals("solo") || type.equals("band"))                return type;
            else    System.out.println("Type must be 'solo' or 'band'.");
        }
    }*/

    public ArtistType readArtistType() {
        while (true) {
            System.out.println("Enter artist type ('solo' or 'band'):");
            Optional<ArtistType> type = ArtistType.parse(scanner.nextLine().trim());
            if (type.isPresent())
                return type.get();
            else
                System.out.println("Type must be 'solo' or 'band'.");
        }
    }

    /*public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max)                    return value;
                else                    System.out.printf("Enter a number from %d to %d.%n", min, max);
            } catch (NumberFormatException ignored) {                //            }
        }
    }*/

    //
    static <T> void printAll(List<T> items, String emptyMessage) {
        if (items.isEmpty())
            System.out.println(emptyMessage);
        else
            items.forEach(System.out::println);
    }

    //

    private Integer readInt(String prompt, int min, int max, boolean optional, String error) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            if (optional && input.isEmpty())
                return null;
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max)
                    return value;
            } catch (NumberFormatException ignored) {

            }
            System.out.println(error);
        }
    }

    public int readPositiveInt(String prompt) {
        return readInt(prompt, 1, Integer.MAX_VALUE, false, "Enter a valid positive number.");
    }

    public Integer readOptionalPositiveInt(String prompt) {
        return readInt(prompt, 1, Integer.MAX_VALUE, true, "Enter a valid positive number, or leave blank to skip.");
    }

    public int readIntInRange(String prompt, int min, int max) {
        return readInt(prompt, min, max, false, "Enter a number from " + min + " to " + max + ".");
    }
}