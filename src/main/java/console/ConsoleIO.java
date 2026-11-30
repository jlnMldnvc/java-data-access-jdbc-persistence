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

    /*public ArtistType readArtistType() {
        while (true) {
            System.out.println("Enter artist type ('solo' or 'band'):");
            Optional<ArtistType> type = ArtistType.parse(scanner.nextLine().trim());
            if (type.isPresent())                return type.get();
            else                System.out.println("Type must be 'solo' or 'band'.");
        }
    }*/
    public ArtistType readArtistType() {
        while (true) {
            String input = readRequiredText("Enter artist type ('solo' or 'band'):");
            Optional<ArtistType> parsed = ArtistType.parse(input);
            if (parsed.isPresent())
                return parsed.get();
            System.out.println("Type must be 'solo' or 'band'.");
        }
    }
    //
    public ArtistType readArtistTypeOrKeep(ArtistType current) {
        while (true) {
            String input = readOptionalText("New type, 'solo' or 'band' (leave blank to keep '" + current + "'):");
            if (input == null)
                return current;
            Optional<ArtistType> parsed = ArtistType.parse(input);
            if (parsed.isPresent())
                return parsed.get();
            System.out.println("Type must be 'solo' or 'band'.");
        }
    }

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

    //

    public String readTextOrKeep(String label, String current) {
        String value = readOptionalText(label + " (leave blank to keep '" + current + "'):");
        return value != null ? value : current;
    }

    public int readPositiveIntOrKeep(String label, int current) {
        Integer value = readOptionalPositiveInt(label + " (leave blank to keep " + current + "):");
        return value != null ? value : current;
    }

    // za polja koja mogu da se obrišu (npr. sajt): prazno = zadrži, "null" = obriši
    public String readTextKeepOrClear(String label, String current) {
        String shown = current == null ? "none" : "'" + current + "'";
        String value = readOptionalText(label + " (leave blank to keep " + shown + ", or enter 'null' to remove it):");
        if (value == null)
            return current;
        return value.equalsIgnoreCase("null") ? null : value;
    }

    //
    public Integer readIntKeepOrClear(String label, Integer current) {
        String shown = current == null ? "none" : String.valueOf(current);
        while (true) {
            String input = readOptionalText(label + " (leave blank to keep " + shown + ", or enter 'null' to clear):");
            if (input == null)
                return current;
            if (input.equalsIgnoreCase("null"))
                return null;
            try {
                int value = Integer.parseInt(input);
                if (value > 0)
                    return value;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Enter a valid positive number, 'null' to clear, or leave blank to keep.");
        }
    }
    //
}