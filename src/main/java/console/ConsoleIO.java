package console;

import model.ArtistType;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;

public record ConsoleIO(Scanner scanner) {
    //
    private static final String CLEAR_KEYWORD = "null";
    //

    /** basic text  */
    public String readRequiredText(String prompt) {
        while (true) {
            //System.out.println(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            /*else*/ System.out.println("This value is required.");
        }
    }

    public String readOptionalText(String prompt) {
        //System.out.println(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : value;
    }

    /** internals   */
    private String readLine(String prompt) {
        System.out.println(prompt);
        try {
            return scanner.nextLine().trim();
        } catch (NoSuchElementException e) {
            throw new RuntimeException("Input stream closed");
        }
    }

    private static Integer tryParseInt(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** artist type */
    public ArtistType readArtistType() {
        /*while (true) {
            String input = readRequiredText("Enter artist type ('solo' or 'band'):");
            Optional<ArtistType> parsed = ArtistType.parse(input);
            if (parsed.isPresent()) return parsed.get();
            System.out.println("Type must be 'solo' or 'band'.");
        }*/
        return promptArtistType("Enter artist type ('solo' or 'band'):", null);
    }

    //
    public ArtistType readArtistTypeOrKeep(ArtistType current) {
        /*while (true) {
            String input = readOptionalText("New type, 'solo' or 'band' (leave blank to keep '" + current + "'):");
            if (input == null) return current;
            Optional<ArtistType> parsed = ArtistType.parse(input);
            if (parsed.isPresent()) return parsed.get();
            System.out.println("Type must be 'solo' or 'band'.");
        }*/
        return promptArtistType("New type, 'solo' or 'band' (leave blank to keep '" + current + "'):", current);
    }

    // current == null means the value is required
    private ArtistType promptArtistType(String prompt, ArtistType current) {
        while (true) {
            String input = readLine(prompt);
            if (input.isEmpty()) {
                if (current != null) return current;
                System.out.println("This value is required.");
                continue;
            }
            Optional<ArtistType> parsed = ArtistType.parse(input);
            if (parsed.isPresent()) return parsed.get();
            System.out.println("Type must be 'solo' or 'band'.");
        }
    }

    /**  output */
    static <T> void printAll(List<T> items, String emptyMessage) {
        if (items.isEmpty()) System.out.println(emptyMessage);
        else items.forEach(System.out::println);
    }

    /** numbers */
    private Integer readInt(String prompt, int min, int max, boolean optional, String error) {
        //
        if (min > max) throw new IllegalArgumentException("min must not be greater than max");
        //
        while (true) {
            /*System.out.println(prompt);
            String input = scanner.nextLine().trim();*/
            String input = readLine(prompt);

            if (optional && input.isEmpty()) return null;
            //try {
            /*int value = Integer.parseInt(input);
            if (value >= min && value <= max) return value;*/

            Integer value = tryParseInt(input);
            if (value != null && value >= min && value <= max) return value;

            /*} catch (NumberFormatException ignored) {
            }*/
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

    /** edit helpers: blank keeps the current value */
    public String readTextOrKeep(String label, String current) {
        String value = readOptionalText(label + " (leave blank to keep '" + current + "'):");
        return value != null ? value : current;
    }

    public int readPositiveIntOrKeep(String label, int current) {
        Integer value = readOptionalPositiveInt(label + " (leave blank to keep " + current + "):");
        return value != null ? value : current;
    }

    // blank keeps the current value, "null" clears it
    public String readTextKeepOrClear(String label, String current) {
        String shown = current == null ? "none" : "'" + current + "'";
        String value = readOptionalText(label + " (leave blank to keep " + shown + ", or enter 'null' to remove it):");
        if (value == null) return current;
        //return value.equalsIgnoreCase("null") ? null : value;
        return value.equalsIgnoreCase(CLEAR_KEYWORD) ? null : value;
    }

    //
    public Integer readIntKeepOrClear(String label, Integer current) {
        String shown = current == null ? "none" : String.valueOf(current);
        while (true) {
            //String input = readOptionalText(label + " (leave blank to keep " + shown + ", or enter 'null' to clear):");
            String input = readOptionalText(label + " (leave blank to keep " + shown + ", or enter '" + CLEAR_KEYWORD + "' to clear):");

            if (input == null) return current;

            //if (input.equalsIgnoreCase("null")) return null;
            if (input.equalsIgnoreCase(CLEAR_KEYWORD)) return null;

            /*try {*/
            //int value = Integer.parseInt(input);
            Integer value = tryParseInt(input);
            //if (value > 0) return value;
            if (value != null && value > 0) return value;
            /*} catch (NumberFormatException ignored) {
            }*/
            //System.out.println("Enter a valid positive number, 'null' to clear, or leave blank to keep.");
            System.out.println("Enter a valid positive number, '" + CLEAR_KEYWORD + "' to clear, or leave blank to keep.");
        }
    }

    /** confirmation    */
    public boolean readConfirmation(String prompt) {
        while (true) {
            String input = readRequiredText(prompt + " (yes/no):").toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            System.out.println("Enter yes or no.");
        }
    }
    //
}